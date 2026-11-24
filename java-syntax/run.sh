#!/usr/bin/env bash
# Java 学习练习一键运行
# 用法: ./run.sh 01  (默认 01)   01~06 直接跑源码，07 走 Maven
set -euo pipefail
cd "$(dirname "$0")"

num=${1:-01}
num=$(printf "%02d" "$((10#$num))")
dir=$(ls -d "./${num}"-*/ 2>/dev/null | head -1)

if [ -z "$dir" ]; then
  echo "没有找到第 ${num} 章，可用的章节："
  ls -d ./*/ | grep -E '^\./[0-9]{2}-' || true
  exit 1
fi

if [ -f "${dir}pom.xml" ]; then
  # Maven 工程章节：编译、跑 main、跑测试
  cd "$dir"
  mvn -q compile
  java -Dfile.encoding=UTF-8 -cp target/classes com.example.App
  echo "--- mvn test ---"
  mvn -q test
else
  java -Dfile.encoding=UTF-8 "${dir}"*.java
fi
