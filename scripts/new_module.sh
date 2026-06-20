#!/bin/bash

create_module() {
  local module_type=$1
  local module_name=$2
  local base_dir

  case "$module_type" in
    "common")
      base_dir="common"
      ;;
    "feature")
      base_dir="features"
      ;;
    "app")
      base_dir="apps"
      ;;
    *)
      echo "Invalid module type. Use 'common', 'feature' or 'app'."
      exit 1
      ;;
  esac

  local module_dir="$base_dir/$module_name"
  local settings_file="$base_dir/settings-$module_type.gradle.kts"

  if [[ -d "$module_dir" ]]; then
      echo "Error: Module $module_name already exists in $base_dir directory."
      exit 1
  fi

  local plugin_id
  if [[ "$module_type" == "app" ]]; then
      plugin_id="ru.kram.sandbox.application"
  else
      plugin_id="ru.kram.sandbox.library"
  fi

  local package_path
  local namespace_package
  if [[ "$module_type" == "app" ]]; then
      package_path="ru/kram/sandbox/$module_name"
      namespace_package="ru.kram.sandbox.$module_name"
  else
      package_path="ru/kram/sandbox/$module_type/$module_name"
      namespace_package="ru.kram.sandbox.$module_type.$module_name"
  fi

  mkdir -p "$module_dir/src/main/java/$package_path"
  mkdir -p "$module_dir/src/main/res"

  cat <<EOF > "$module_dir/build.gradle.kts"
plugins {
    id("$plugin_id")
}

android {
    namespace = "$namespace_package"
}

dependencies {

}
EOF

  cat <<EOF > "$module_dir/.gitignore"
/build
EOF

  if [[ -s "$settings_file" ]]; then
      echo "" >> "$settings_file"
    fi

    echo "include(\"$base_dir:$module_name\")" >> "$settings_file"

  echo "Module $module_name created in $base_dir directory."
}

if [[ $# -ne 2 ]]; then
  echo "Usage: $0 <common|feature|app> <module_name>"
  exit 1
fi

create_module "$1" "$2"