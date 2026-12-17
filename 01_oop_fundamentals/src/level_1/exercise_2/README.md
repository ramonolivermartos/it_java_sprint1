# Exercise 2 — Car

## Quin d'aquests atributs pot ser inicialitzat des del constructor?

- `model` and `power` can be initialized in the constructor. `BRAND` cannot,
  because it is `final` `static`: it belongs to the class, not to each object.

## Quin no es pot modificar mai?

- `BRAND` can never be modified, because it is `static final`.
- `power` is `final`, so once it is initialized in the constructor,
  its value cannot be changed.

## Quin afecta totes les instàncies de la classe?

- `BRAND`, because it is `static`: there is only one copy, shared by all instances.