# Triangle Minimum Path Sum (Java, Maven)

Поиск **минимальной суммы пути** от вершины треугольника до основания (DP `O(n^2)`).
Есть CLI с ключами `-f/--file` и `--show-path`.

## Запуск проекта

### Maven + fat-jar
```bash
# Сборка (скачает зависимости и соберёт исполняемый jar)
mvn -q -DskipTests package

# Запуск
java -jar target/triangle-minpath-1.0.0-jar-with-dependencies.jar -f examples/triangle1.json --show-path
# вывод:
# 11
# path: 2 -> 3 -> 5 -> 1
```

### Тесты
```bash
mvn -q test
```

## Формат входа
JSON-массив массивов, например:
```json
[[2],[3,4],[6,5,7],[4,1,8,3]]
```

## Сложность
Время `O(n^2)`, память `O(n^2)` для восстановления пути (можно снизить до `O(n)` без пути).

## Автор: Богдан Митрофанов
GitHub: https://github.com/mitrofanovbp