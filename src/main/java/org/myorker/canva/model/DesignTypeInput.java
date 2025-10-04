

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
public class DesignTypeInput extends AbstractOpenApiSchema {
    private static final Logger log = Logger.getLogger(DesignTypeInput.class.getName());

    public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
        @SuppressWarnings("unchecked")
        @Override
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
            if (!DesignTypeInput.class.isAssignableFrom(type.getRawType())) {
                return null; // this class only serializes 'DesignTypeInput' and its subtypes
            }
            final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<PresetDesignTypeInput> adapterPresetDesignTypeInput = gson.getDelegateAdapter(this, TypeToken.get(PresetDesignTypeInput.class));
            final TypeAdapter<CustomDesignTypeInput> adapterCustomDesignTypeInput = gson.getDelegateAdapter(this, TypeToken.get(CustomDesignTypeInput.class));

            return (TypeAdapter<T>) new TypeAdapter<DesignTypeInput>() {
                @Override
                public void write(JsonWriter out, DesignTypeInput value) throws IOException {
                    if (value == null || value.getActualInstance() == null) {
                        elementAdapter.write(out, null);
                        return;
                    }

                    // check if the actual instance is of the type `PresetDesignTypeInput`
                    if (value.getActualInstance() instanceof PresetDesignTypeInput) {
                        JsonElement element = adapterPresetDesignTypeInput.toJsonTree((PresetDesignTypeInput)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `CustomDesignTypeInput`
                    if (value.getActualInstance() instanceof CustomDesignTypeInput) {
                        JsonElement element = adapterCustomDesignTypeInput.toJsonTree((CustomDesignTypeInput)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    throw new IOException("Failed to serialize as the type doesn't match oneOf schemas: CustomDesignTypeInput, PresetDesignTypeInput");
                }

                @Override
                public DesignTypeInput read(JsonReader in) throws IOException {
                    Object deserialized = null;
                    JsonElement jsonElement = elementAdapter.read(in);

                    int match = 0;
                    ArrayList<String> errorMessages = new ArrayList<>();
                    TypeAdapter actualAdapter = elementAdapter;

                    // deserialize PresetDesignTypeInput
                    try {
                        // validate the JSON object to see if any exception is thrown
                        PresetDesignTypeInput.validateJsonElement(jsonElement);
                        actualAdapter = adapterPresetDesignTypeInput;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'PresetDesignTypeInput'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for PresetDesignTypeInput failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'PresetDesignTypeInput'", e);
                    }
                    // deserialize CustomDesignTypeInput
                    try {
                        // validate the JSON object to see if any exception is thrown
                        CustomDesignTypeInput.validateJsonElement(jsonElement);
                        actualAdapter = adapterCustomDesignTypeInput;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'CustomDesignTypeInput'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for CustomDesignTypeInput failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'CustomDesignTypeInput'", e);
                    }

                    if (match == 1) {
                        DesignTypeInput ret = new DesignTypeInput();
                        ret.setActualInstance(actualAdapter.fromJsonTree(jsonElement));
                        return ret;
                    }

                    throw new IOException(String.format("Failed deserialization for DesignTypeInput: %d classes match result, expected 1. Detailed failure message for oneOf schemas: %s. JSON: %s", match, errorMessages, jsonElement.toString()));
                }
            }.nullSafe();
        }
    }

    // store a list of schema names defined in oneOf
    public static final Map<String, Class<?>> schemas = new HashMap<String, Class<?>>();

    public DesignTypeInput() {
        super("oneOf", Boolean.FALSE);
    }

    public DesignTypeInput(Object o) {
        super("oneOf", Boolean.FALSE);
        setActualInstance(o);
    }

    static {
        schemas.put("PresetDesignTypeInput", PresetDesignTypeInput.class);
        schemas.put("CustomDesignTypeInput", CustomDesignTypeInput.class);
    }

    @Override
    public Map<String, Class<?>> getSchemas() {
        return DesignTypeInput.schemas;
    }

    /**
     * Set the instance that matches the oneOf child schema, check
     * the instance parameter is valid against the oneOf child schemas:
     * CustomDesignTypeInput, PresetDesignTypeInput
     *
     * It could be an instance of the 'oneOf' schemas.
     */
    @Override
    public void setActualInstance(Object instance) {
        if (instance instanceof PresetDesignTypeInput) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof CustomDesignTypeInput) {
            super.setActualInstance(instance);
            return;
        }

        throw new RuntimeException("Invalid instance type. Must be CustomDesignTypeInput, PresetDesignTypeInput");
    }

    /**
     * Get the actual instance, which can be the following:
     * CustomDesignTypeInput, PresetDesignTypeInput
     *
     * @return The actual instance (CustomDesignTypeInput, PresetDesignTypeInput)
     */
    @SuppressWarnings("unchecked")
    @Override
    public Object getActualInstance() {
        return super.getActualInstance();
    }

    /**
     * Get the actual instance of `PresetDesignTypeInput`. If the actual instance is not `PresetDesignTypeInput`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `PresetDesignTypeInput`
     * @throws ClassCastException if the instance is not `PresetDesignTypeInput`
     */
    public PresetDesignTypeInput getPresetDesignTypeInput() throws ClassCastException {
        return (PresetDesignTypeInput)super.getActualInstance();
    }

    /**
     * Get the actual instance of `CustomDesignTypeInput`. If the actual instance is not `CustomDesignTypeInput`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `CustomDesignTypeInput`
     * @throws ClassCastException if the instance is not `CustomDesignTypeInput`
     */
    public CustomDesignTypeInput getCustomDesignTypeInput() throws ClassCastException {
        return (CustomDesignTypeInput)super.getActualInstance();
    }

    /**
     * Validates the JSON Element and throws an exception if issues found
     *
     * @param jsonElement JSON Element
     * @throws IOException if the JSON Element is invalid with respect to DesignTypeInput
     */
    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
        // validate oneOf schemas one by one
        int validCount = 0;
        ArrayList<String> errorMessages = new ArrayList<>();
        // validate the json string with PresetDesignTypeInput
        try {
            PresetDesignTypeInput.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for PresetDesignTypeInput failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with CustomDesignTypeInput
        try {
            CustomDesignTypeInput.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for CustomDesignTypeInput failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        if (validCount != 1) {
            throw new IOException(String.format("The JSON string is invalid for DesignTypeInput with oneOf schemas: CustomDesignTypeInput, PresetDesignTypeInput. %d class(es) match the result, expected 1. Detailed failure message for oneOf schemas: %s. JSON: %s", validCount, errorMessages, jsonElement.toString()));
        }
    }

    /**
     * Create an instance of DesignTypeInput given an JSON string
     *
     * @param jsonString JSON string
     * @return An instance of DesignTypeInput
     * @throws IOException if the JSON string is invalid with respect to DesignTypeInput
     */
    public static DesignTypeInput fromJson(String jsonString) throws IOException {
        return JSON.getGson().fromJson(jsonString, DesignTypeInput.class);
    }

    /**
     * Convert an instance of DesignTypeInput to an JSON string
     *
     * @return JSON string
     */
    public String toJson() {
        return JSON.getGson().toJson(this);
    }
}

