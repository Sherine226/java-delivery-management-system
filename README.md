# Drone Logistics System

A Java console application developed for FIT1051 Assessment Four. It manages
customer orders, parcels, and a first-in, first-out drone delivery queue.

## Features

- Create customers with validated contact and Malaysian delivery address details.
- Create orders containing box and envelope parcels.
- Add multiple content items to a box and select one feature for an envelope.
- Calculate parcel and order costs.
- Determine flight categories: Hazardous, Fragile, or Standard.
- Deliver orders in first-in, first-out order.
- Limit the current drone delivery queue to five parcels.

## Design

- `Parcel` is an abstract class extended by `Box` and `Envelope`.
- `CostCalculation` defines the parcel cost calculation method.
- `ParcelFactory` creates box and envelope objects.
- Enums represent parcel contents, envelope features, and flight categories.
- `ConsoleIO` handles console input/output, while `DroneSystemManage` coordinates
  the application.

## Run

Open the project in IntelliJ IDEA and run `DroneSystemDriver`.
