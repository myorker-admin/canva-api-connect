

package org.myorker.canva.model;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;


import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.JsonElement;

import org.myorker.canva.JSON;

@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class DataTableCell extends AbstractOpenApiSchema {
    private static final Logger log = Logger.getLogger(DataTableCell.class.getName());

    public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
        @SuppressWarnings("unchecked")
        @Override
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
            if (!DataTableCell.class.isAssignableFrom(type.getRawType())) {
                return null; // this class only serializes 'DataTableCell' and its subtypes
            }
            final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<StringDataTableCell> adapterStringDataTableCell = gson.getDelegateAdapter(this, TypeToken.get(StringDataTableCell.class));
            final TypeAdapter<NumberDataTableCell> adapterNumberDataTableCell = gson.getDelegateAdapter(this, TypeToken.get(NumberDataTableCell.class));
            final TypeAdapter<BooleanDataTableCell> adapterBooleanDataTableCell = gson.getDelegateAdapter(this, TypeToken.get(BooleanDataTableCell.class));
            final TypeAdapter<DateDataTableCell> adapterDateDataTableCell = gson.getDelegateAdapter(this, TypeToken.get(DateDataTableCell.class));

            return (TypeAdapter<T>) new TypeAdapter<DataTableCell>() {
                @Override
                public void write(JsonWriter out, DataTableCell value) throws IOException {
                    if (value == null || value.getActualInstance() == null) {
                        elementAdapter.write(out, null);
                        return;
                    }

                    // check if the actual instance is of the type `StringDataTableCell`
                    if (value.getActualInstance() instanceof StringDataTableCell) {
                        JsonElement element = adapterStringDataTableCell.toJsonTree((StringDataTableCell)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `NumberDataTableCell`
                    if (value.getActualInstance() instanceof NumberDataTableCell) {
                        JsonElement element = adapterNumberDataTableCell.toJsonTree((NumberDataTableCell)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `BooleanDataTableCell`
                    if (value.getActualInstance() instanceof BooleanDataTableCell) {
                        JsonElement element = adapterBooleanDataTableCell.toJsonTree((BooleanDataTableCell)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `DateDataTableCell`
                    if (value.getActualInstance() instanceof DateDataTableCell) {
                        JsonElement element = adapterDateDataTableCell.toJsonTree((DateDataTableCell)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    throw new IOException("Failed to serialize as the type doesn't match oneOf schemas: BooleanDataTableCell, DateDataTableCell, NumberDataTableCell, StringDataTableCell");
                }

                @Override
                public DataTableCell read(JsonReader in) throws IOException {
                    Object deserialized = null;
                    JsonElement jsonElement = elementAdapter.read(in);

                    int match = 0;
                    ArrayList<String> errorMessages = new ArrayList<>();
                    TypeAdapter actualAdapter = elementAdapter;

                    // deserialize StringDataTableCell
                    try {
                        // validate the JSON object to see if any exception is thrown
                        StringDataTableCell.validateJsonElement(jsonElement);
                        actualAdapter = adapterStringDataTableCell;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'StringDataTableCell'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for StringDataTableCell failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'StringDataTableCell'", e);
                    }
                    // deserialize NumberDataTableCell
                    try {
                        // validate the JSON object to see if any exception is thrown
                        NumberDataTableCell.validateJsonElement(jsonElement);
                        actualAdapter = adapterNumberDataTableCell;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'NumberDataTableCell'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for NumberDataTableCell failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'NumberDataTableCell'", e);
                    }
                    // deserialize BooleanDataTableCell
                    try {
                        // validate the JSON object to see if any exception is thrown
                        BooleanDataTableCell.validateJsonElement(jsonElement);
                        actualAdapter = adapterBooleanDataTableCell;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'BooleanDataTableCell'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for BooleanDataTableCell failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'BooleanDataTableCell'", e);
                    }
                    // deserialize DateDataTableCell
                    try {
                        // validate the JSON object to see if any exception is thrown
                        DateDataTableCell.validateJsonElement(jsonElement);
                        actualAdapter = adapterDateDataTableCell;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'DateDataTableCell'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for DateDataTableCell failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'DateDataTableCell'", e);
                    }

                    if (match == 1) {
                        DataTableCell ret = new DataTableCell();
                        ret.setActualInstance(actualAdapter.fromJsonTree(jsonElement));
                        return ret;
                    }

                    throw new IOException(String.format("Failed deserialization for DataTableCell: %d classes match result, expected 1. Detailed failure message for oneOf schemas: %s. JSON: %s", match, errorMessages, jsonElement.toString()));
                }
            }.nullSafe();
        }
    }

    // store a list of schema names defined in oneOf
    public static final Map<String, Class<?>> schemas = new HashMap<String, Class<?>>();

    public DataTableCell() {
        super("oneOf", Boolean.FALSE);
    }

    public DataTableCell(Object o) {
        super("oneOf", Boolean.FALSE);
        setActualInstance(o);
    }

    static {
        schemas.put("StringDataTableCell", StringDataTableCell.class);
        schemas.put("NumberDataTableCell", NumberDataTableCell.class);
        schemas.put("BooleanDataTableCell", BooleanDataTableCell.class);
        schemas.put("DateDataTableCell", DateDataTableCell.class);
    }

    @Override
    public Map<String, Class<?>> getSchemas() {
        return DataTableCell.schemas;
    }

    /**
     * Set the instance that matches the oneOf child schema, check
     * the instance parameter is valid against the oneOf child schemas:
     * BooleanDataTableCell, DateDataTableCell, NumberDataTableCell, StringDataTableCell
     *
     * It could be an instance of the 'oneOf' schemas.
     */
    @Override
    public void setActualInstance(Object instance) {
        if (instance instanceof StringDataTableCell) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof NumberDataTableCell) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof BooleanDataTableCell) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof DateDataTableCell) {
            super.setActualInstance(instance);
            return;
        }

        throw new RuntimeException("Invalid instance type. Must be BooleanDataTableCell, DateDataTableCell, NumberDataTableCell, StringDataTableCell");
    }

    /**
     * Get the actual instance, which can be the following:
     * BooleanDataTableCell, DateDataTableCell, NumberDataTableCell, StringDataTableCell
     *
     * @return The actual instance (BooleanDataTableCell, DateDataTableCell, NumberDataTableCell, StringDataTableCell)
     */
    @SuppressWarnings("unchecked")
    @Override
    public Object getActualInstance() {
        return super.getActualInstance();
    }

    /**
     * Get the actual instance of `StringDataTableCell`. If the actual instance is not `StringDataTableCell`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `StringDataTableCell`
     * @throws ClassCastException if the instance is not `StringDataTableCell`
     */
    public StringDataTableCell getStringDataTableCell() throws ClassCastException {
        return (StringDataTableCell)super.getActualInstance();
    }

    /**
     * Get the actual instance of `NumberDataTableCell`. If the actual instance is not `NumberDataTableCell`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `NumberDataTableCell`
     * @throws ClassCastException if the instance is not `NumberDataTableCell`
     */
    public NumberDataTableCell getNumberDataTableCell() throws ClassCastException {
        return (NumberDataTableCell)super.getActualInstance();
    }

    /**
     * Get the actual instance of `BooleanDataTableCell`. If the actual instance is not `BooleanDataTableCell`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `BooleanDataTableCell`
     * @throws ClassCastException if the instance is not `BooleanDataTableCell`
     */
    public BooleanDataTableCell getBooleanDataTableCell() throws ClassCastException {
        return (BooleanDataTableCell)super.getActualInstance();
    }

    /**
     * Get the actual instance of `DateDataTableCell`. If the actual instance is not `DateDataTableCell`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `DateDataTableCell`
     * @throws ClassCastException if the instance is not `DateDataTableCell`
     */
    public DateDataTableCell getDateDataTableCell() throws ClassCastException {
        return (DateDataTableCell)super.getActualInstance();
    }

    /**
     * Validates the JSON Element and throws an exception if issues found
     *
     * @param jsonElement JSON Element
     * @throws IOException if the JSON Element is invalid with respect to DataTableCell
     */
    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
        // validate oneOf schemas one by one
        int validCount = 0;
        ArrayList<String> errorMessages = new ArrayList<>();
        // validate the json string with StringDataTableCell
        try {
            StringDataTableCell.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for StringDataTableCell failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with NumberDataTableCell
        try {
            NumberDataTableCell.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for NumberDataTableCell failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with BooleanDataTableCell
        try {
            BooleanDataTableCell.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for BooleanDataTableCell failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with DateDataTableCell
        try {
            DateDataTableCell.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for DateDataTableCell failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        if (validCount != 1) {
            throw new IOException(String.format("The JSON string is invalid for DataTableCell with oneOf schemas: BooleanDataTableCell, DateDataTableCell, NumberDataTableCell, StringDataTableCell. %d class(es) match the result, expected 1. Detailed failure message for oneOf schemas: %s. JSON: %s", validCount, errorMessages, jsonElement.toString()));
        }
    }

    /**
     * Create an instance of DataTableCell given an JSON string
     *
     * @param jsonString JSON string
     * @return An instance of DataTableCell
     * @throws IOException if the JSON string is invalid with respect to DataTableCell
     */
    public static DataTableCell fromJson(String jsonString) throws IOException {
        return JSON.getGson().fromJson(jsonString, DataTableCell.class);
    }

    /**
     * Convert an instance of DataTableCell to an JSON string
     *
     * @return JSON string
     */
    public String toJson() {
        return JSON.getGson().toJson(this);
    }
}

