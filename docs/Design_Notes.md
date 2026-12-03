# LearnTrack – Design Notes

## 1. Why ArrayList Instead of Array?

LearnTrack uses ArrayList to store Student, Course and Enrollment objects.

Arrays have a fixed size, whereas ArrayList can grow dynamically. Since the number of students, courses and enrollments is not known in advance, ArrayList is more suitable for this application.

The repositories use `add()` to store records, and the menu uses `isEmpty()` to check whether a result list has any records to display.

## 2. Where Static Members Are Used and Why

Static members are used in the following classes:

- **IdGenerator:** Static methods use a separate counter for each record type to assign IDs during an application session.
- **InputValidator:** Static methods validate inputs without requiring object creation.
- **MenuOptions and AppConstants:** Static final variables store fixed menu options and application messages.
- **Main:** Static methods handle console operations and menu functionality.

Static members are used because these functionalities belong to the class rather than individual objects.

## 3. Where Inheritance Is Used and Its Benefits

The Student class extends the Person class.

`Person` holds the ID, name and email fields. `Student` uses the inherited getters and setters for those fields and adds its own `batch` and `active` fields.

The `Student` constructor calls `super` to initialize the `Person` fields. `Student` also overrides `displayName()` and calls `super.displayName()` to reuse the name formatting before adding the batch. The menu calls `displayName()` through a `Person` reference, and Java runs the `Student` override.

Inheritance provides the following benefits:

- Code reusability.
- Reduced code duplication.
- Better class organization.
- Easier extension of existing classes.
