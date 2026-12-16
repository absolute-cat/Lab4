# Транспорт і пасажири (Generics)

Програма на Java з ієрархією транспортних засобів, які перевозять різні типи пасажирів. Обмеження на пасажирів задані через узагальнене програмування (generics). Це Simple Tasks, завдання 4.1.

## Опис

Транспортні засоби: **автобус, таксі, пожежна машина, поліцейська машина**.
Пасажири: **звичайний пасажир, пожежник, поліцейський**.

| Транспорт | Кого перевозить | Як задано обмеження |
|-----------|-----------------|---------------------|
| Автобус | будь-кого | `Bus<T extends Human>` |
| Таксі | будь-кого | `Taxi<T extends Human>` |
| Пожежна машина | тільки пожежників | `FireTruck extends Car<Firefighter>` |
| Поліцейська машина | тільки поліцейських | `PoliceCar extends Car<Policeman>` |

Якщо спробувати посадити «чужого» пасажира, програма не скомпілюється:

```java
fireTruck.boardPassenger(new Passenger("Анна"));
// error: incompatible types: Passenger cannot be converted to Firefighter
```

Кожен транспортний засіб уміє:

- `getMaxSeats()`: повертає максимальну кількість місць;
- `getOccupiedSeats()`: повертає кількість зайнятих місць;
- `boardPassenger(T)`: садить пасажира; якщо місць немає, кидає `NoFreeSeatsException`;
- `dropPassenger(T)`: висаджує пасажира; якщо його немає в транспорті, кидає `PassengerNotFoundException`;
- `boardAll(Collection<? extends T>)`: садить групу пасажирів.

Клас `Road` рахує кількість людей у всіх транспортних засобах на ділянці дороги.

## Де використано wildcard

- `Road.carsInRoad`: `List<Vehicle<? extends Human>>`. На одній дорозі можуть бути транспортні засоби з різними типами пасажирів.
- `Road.addCarToRoad(Vehicle<? extends Human> car)`: приймає і `Bus<Human>`, і `FireTruck`, і `PoliceCar`.
- `Vehicle.boardAll(Collection<? extends T> group)`: у `Bus<Human>` можна посадити `List<Policeman>`.

## Структура проєкту

```
src/
├── Human.java                      — абстрактна людина
├── Passenger.java                  — звичайний пасажир
├── Firefighter.java                — пожежник
├── Policeman.java                  — поліцейський
├── Vehicle.java                    — абстрактний транспортний засіб Vehicle<T extends Human>
├── Car.java                        — легковий автомобіль Car<T extends Human>
├── Bus.java                        — автобус
├── Taxi.java                       — таксі
├── FireTruck.java                  — пожежна машина
├── PoliceCar.java                  — поліцейська машина
├── Road.java                       — ділянка дороги
├── NoFreeSeatsException.java       — немає вільних місць
├── PassengerNotFoundException.java — пасажира немає в транспорті
└── Main.java                       — демонстрація
test/
├── VehicleTest.java                — тести наповнення транспорту (11 тестів)
└── RoadTest.java                   — тести підрахунку людей на дорозі (4 тести)
```

## Запуск в IntelliJ IDEA

1. Скопіювати `src` і `test` у проєкт.
2. Правою кнопкою на папці `test` → **Mark Directory as → Test Sources Root**.
3. Відкрити будь-який тест. На рядку `import org.junit...` натиснути **Alt+Enter** → **Add 'JUnit5' to classpath**.
4. Запуск демонстрації: ▶ біля `main` у `Main.java`.
5. Запуск тестів: правою кнопкою на папці `test` → **Run 'All Tests'**.

Потрібна Java 17 або новіша.

## Приклад роботи

```
=== Посадка пасажирів ===
Автобус №25: зайнято 4 з 30 місць [Пасажир Анна, Пожежник Сергій, Поліцейський Марія, Поліцейський Тарас]
Таксі: зайнято 1 з 4 місць [Пасажир Іван]
Пожежна машина: зайнято 2 з 2 місць [Пожежник Петро, Пожежник Олег]
Поліцейська машина: зайнято 1 з 4 місць [Поліцейський Олена]

=== Виключні ситуації ===
NoFreeSeatsException: У транспорті "Пожежна машина" немає вільних місць (2 з 2), Пожежник Василь не може сісти
PassengerNotFoundException: Пасажир Анна не їде в транспорті "Таксі"

=== Дорога ===
Транспортних засобів на дорозі: 4
Людей на дорозі: 7
```
