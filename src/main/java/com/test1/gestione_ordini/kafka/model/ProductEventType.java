package com.test1.gestione_ordini.kafka.model;

/** Tipo di evento pubblicato quando cambia un prodotto. */
public enum ProductEventType {
    CREATED,
    UPDATED,
    DELETED
}
