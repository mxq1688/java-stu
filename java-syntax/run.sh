#!/usr/bin/env bash
# Java 快速入门 — 一键运行指定章节
# 用法:
#   ./run.sh            # 跑全部
#   ./run.sh 01         # 只跑 01-basics
#   ./run.sh 02 03      # 跑 02 和 03
set -euo pipefail
cd "$(dirname "$0")"

# 可用章节
all_chapters=(01-basics 02-oop 03-collections 04-exceptions-io 05-stdlib 06-concurrency)
declare -A main_class=(
    ["01-basics"]="Basics"
    ["02-oop"]="Oop"
    ["03-collections"]="CollectionsDemo"
    ["04-exceptions-io"]="ExceptionsAndIo"
    ["05-stdlib"]="StdLib"
    ["06-concurrency"]="Concurrency"
)

# 解析参数
targets=()
if [ $# -eq 0 ]; then
    targets=("${all_chapters[@]}")
else
    for arg in "$@"; do
        # 支持 01 或 01-basics 格式
        full=$(echo "$arg" | grep -qE '^[0-9]+-' && echo "$arg" || true)
        if [ -z "$full" ]; then
            for ch in "${all_chapters[@]}"; do
                if [[ "$ch" == ${arg}-* ]]; then
                    full="$ch"
                    break
                fi
            done
        fi
        if [ -z "$full" ]; then
            echo "❌ 未知章节: $arg"
            exit 1
        fi
        targets+=("$full")
    done
fi

# 运行
for ch in "${targets[@]}"; do
    echo ""
    echo "========== $ch =========="
    java -Dfile.encoding=UTF-8 "$ch/${main_class[$ch]}.java"
done
