# Slime Rancher 2: Rainbow Island (Minecraft 26.3 — Fabric)

## Что включено / What's Included
- **Все 26 слаймов из Slime Rancher 2**: Pink, Cotton, Tabby, Phosphor, Angler, Rock, Batty, Flutter, Ringtail, Boom, Honey, Crystal, Hunter, Saber, Tangle, Dervish, Twin, Sloomber, Hyper, Puddle, Fire, Yolky, Gold, Lucky, Shadow, The Tarr.
- **Игровые 3D-модели и анимации**: Многослойное округлое тело с анимацией сжатия/растяжения при прыжках, уши (кроличьи, кошачьи, летучей мыши, енота), крылья, вращающееся кольцо Дервиша, орбитальные сферы Близнецов, фонарик Удильщика, шипы, клыки и готовые `.bbmodel` файлы для Blockbench (`assets/slimerancher2/models/entity/bbmodel/`).
- **Все 6 биомов**: The Conservatory, Rainbow Fields, Starlight Strand, Ember Valley, Powderfall Bluffs, The Grey Labyrinth.
- **Механики ранчо**: Вакпак (притягивание + импульсная волна), Ларго (слияние при поедании чужого плорта), Варры (опасны, растворяются в воде), Плорт-маркет с динамическими ценами, Слаймопедия, все 21 вид еды и 9 блоков.
- **Полная русская и английская локализация** (`ru_ru.json` и `en_us.json`).

## Как собрать `.jar` файл (требуется Java 25 и интернет)
1. Распакуйте архив в любую папку.
2. Убедитесь, что установлена **Java 25** (обязательно для Minecraft 26.3).
3. Выполните в терминале:
   ```bash
   gradle build
   ```
   (или `gradlew build`, если добавите Gradle Wrapper 9.6.0).
4. Готовый мод появится в `build/libs/slimerancher2-1.0.0.jar`.
5. Скопируйте `.jar` вместе с **Fabric API 0.165.2+26.3** в папку `.minecraft/mods/`.
