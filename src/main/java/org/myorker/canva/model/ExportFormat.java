

package org.myorker.canva.model;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;


import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.HashMap;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.JsonElement;

import org.myorker.canva.JSON;

@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class ExportFormat extends AbstractOpenApiSchema {
    private static final Logger log = Logger.getLogger(ExportFormat.class.getName());

    public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
        @SuppressWarnings("unchecked")
        @Override
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
            if (!ExportFormat.class.isAssignableFrom(type.getRawType())) {
                return null; // this class only serializes 'ExportFormat' and its subtypes
            }
            final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<PdfExportFormat> adapterPdfExportFormat = gson.getDelegateAdapter(this, TypeToken.get(PdfExportFormat.class));
            final TypeAdapter<JpgExportFormat> adapterJpgExportFormat = gson.getDelegateAdapter(this, TypeToken.get(JpgExportFormat.class));
            final TypeAdapter<PngExportFormat> adapterPngExportFormat = gson.getDelegateAdapter(this, TypeToken.get(PngExportFormat.class));
            final TypeAdapter<PptxExportFormat> adapterPptxExportFormat = gson.getDelegateAdapter(this, TypeToken.get(PptxExportFormat.class));
            final TypeAdapter<GifExportFormat> adapterGifExportFormat = gson.getDelegateAdapter(this, TypeToken.get(GifExportFormat.class));
            final TypeAdapter<Mp4ExportFormat> adapterMp4ExportFormat = gson.getDelegateAdapter(this, TypeToken.get(Mp4ExportFormat.class));

            return (TypeAdapter<T>) new TypeAdapter<ExportFormat>() {
                @Override
                public void write(JsonWriter out, ExportFormat value) throws IOException {
                    if (value == null || value.getActualInstance() == null) {
                        elementAdapter.write(out, null);
                        return;
                    }

                    // check if the actual instance is of the type `PdfExportFormat`
                    if (value.getActualInstance() instanceof PdfExportFormat) {
                        JsonElement element = adapterPdfExportFormat.toJsonTree((PdfExportFormat)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `JpgExportFormat`
                    if (value.getActualInstance() instanceof JpgExportFormat) {
                        JsonElement element = adapterJpgExportFormat.toJsonTree((JpgExportFormat)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `PngExportFormat`
                    if (value.getActualInstance() instanceof PngExportFormat) {
                        JsonElement element = adapterPngExportFormat.toJsonTree((PngExportFormat)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `PptxExportFormat`
                    if (value.getActualInstance() instanceof PptxExportFormat) {
                        JsonElement element = adapterPptxExportFormat.toJsonTree((PptxExportFormat)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `GifExportFormat`
                    if (value.getActualInstance() instanceof GifExportFormat) {
                        JsonElement element = adapterGifExportFormat.toJsonTree((GifExportFormat)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `Mp4ExportFormat`
                    if (value.getActualInstance() instanceof Mp4ExportFormat) {
                        JsonElement element = adapterMp4ExportFormat.toJsonTree((Mp4ExportFormat)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    throw new IOException("Failed to serialize as the type doesn't match oneOf schemas: GifExportFormat, JpgExportFormat, Mp4ExportFormat, PdfExportFormat, PngExportFormat, PptxExportFormat");
                }

                @Override
                public ExportFormat read(JsonReader in) throws IOException {
                    Object deserialized = null;
                    JsonElement jsonElement = elementAdapter.read(in);

                    int match = 0;
                    ArrayList<String> errorMessages = new ArrayList<>();
                    TypeAdapter actualAdapter = elementAdapter;

                    // deserialize PdfExportFormat
                    try {
                        // validate the JSON object to see if any exception is thrown
                        PdfExportFormat.validateJsonElement(jsonElement);
                        actualAdapter = adapterPdfExportFormat;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'PdfExportFormat'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for PdfExportFormat failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'PdfExportFormat'", e);
                    }
                    // deserialize JpgExportFormat
                    try {
                        // validate the JSON object to see if any exception is thrown
                        JpgExportFormat.validateJsonElement(jsonElement);
                        actualAdapter = adapterJpgExportFormat;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'JpgExportFormat'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for JpgExportFormat failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'JpgExportFormat'", e);
                    }
                    // deserialize PngExportFormat
                    try {
                        // validate the JSON object to see if any exception is thrown
                        PngExportFormat.validateJsonElement(jsonElement);
                        actualAdapter = adapterPngExportFormat;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'PngExportFormat'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for PngExportFormat failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'PngExportFormat'", e);
                    }
                    // deserialize PptxExportFormat
                    try {
                        // validate the JSON object to see if any exception is thrown
                        PptxExportFormat.validateJsonElement(jsonElement);
                        actualAdapter = adapterPptxExportFormat;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'PptxExportFormat'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for PptxExportFormat failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'PptxExportFormat'", e);
                    }
                    // deserialize GifExportFormat
                    try {
                        // validate the JSON object to see if any exception is thrown
                        GifExportFormat.validateJsonElement(jsonElement);
                        actualAdapter = adapterGifExportFormat;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'GifExportFormat'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for GifExportFormat failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'GifExportFormat'", e);
                    }
                    // deserialize Mp4ExportFormat
                    try {
                        // validate the JSON object to see if any exception is thrown
                        Mp4ExportFormat.validateJsonElement(jsonElement);
                        actualAdapter = adapterMp4ExportFormat;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'Mp4ExportFormat'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for Mp4ExportFormat failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'Mp4ExportFormat'", e);
                    }

                    if (match == 1) {
                        ExportFormat ret = new ExportFormat();
                        ret.setActualInstance(actualAdapter.fromJsonTree(jsonElement));
                        return ret;
                    }

                    throw new IOException(String.format("Failed deserialization for ExportFormat: %d classes match result, expected 1. Detailed failure message for oneOf schemas: %s. JSON: %s", match, errorMessages, jsonElement.toString()));
                }
            }.nullSafe();
        }
    }

    // store a list of schema names defined in oneOf
    public static final Map<String, Class<?>> schemas = new HashMap<String, Class<?>>();

    public ExportFormat() {
        super("oneOf", Boolean.FALSE);
    }

    public ExportFormat(Object o) {
        super("oneOf", Boolean.FALSE);
        setActualInstance(o);
    }

    static {
        schemas.put("PdfExportFormat", PdfExportFormat.class);
        schemas.put("JpgExportFormat", JpgExportFormat.class);
        schemas.put("PngExportFormat", PngExportFormat.class);
        schemas.put("PptxExportFormat", PptxExportFormat.class);
        schemas.put("GifExportFormat", GifExportFormat.class);
        schemas.put("Mp4ExportFormat", Mp4ExportFormat.class);
    }

    @Override
    public Map<String, Class<?>> getSchemas() {
        return ExportFormat.schemas;
    }

    /**
     * Set the instance that matches the oneOf child schema, check
     * the instance parameter is valid against the oneOf child schemas:
     * GifExportFormat, JpgExportFormat, Mp4ExportFormat, PdfExportFormat, PngExportFormat, PptxExportFormat
     *
     * It could be an instance of the 'oneOf' schemas.
     */
    @Override
    public void setActualInstance(Object instance) {
        if (instance instanceof PdfExportFormat) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof JpgExportFormat) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof PngExportFormat) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof PptxExportFormat) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof GifExportFormat) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof Mp4ExportFormat) {
            super.setActualInstance(instance);
            return;
        }

        throw new RuntimeException("Invalid instance type. Must be GifExportFormat, JpgExportFormat, Mp4ExportFormat, PdfExportFormat, PngExportFormat, PptxExportFormat");
    }

    /**
     * Get the actual instance, which can be the following:
     * GifExportFormat, JpgExportFormat, Mp4ExportFormat, PdfExportFormat, PngExportFormat, PptxExportFormat
     *
     * @return The actual instance (GifExportFormat, JpgExportFormat, Mp4ExportFormat, PdfExportFormat, PngExportFormat, PptxExportFormat)
     */
    @SuppressWarnings("unchecked")
    @Override
    public Object getActualInstance() {
        return super.getActualInstance();
    }

    /**
     * Get the actual instance of `PdfExportFormat`. If the actual instance is not `PdfExportFormat`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `PdfExportFormat`
     * @throws ClassCastException if the instance is not `PdfExportFormat`
     */
    public PdfExportFormat getPdfExportFormat() throws ClassCastException {
        return (PdfExportFormat)super.getActualInstance();
    }

    /**
     * Get the actual instance of `JpgExportFormat`. If the actual instance is not `JpgExportFormat`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `JpgExportFormat`
     * @throws ClassCastException if the instance is not `JpgExportFormat`
     */
    public JpgExportFormat getJpgExportFormat() throws ClassCastException {
        return (JpgExportFormat)super.getActualInstance();
    }

    /**
     * Get the actual instance of `PngExportFormat`. If the actual instance is not `PngExportFormat`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `PngExportFormat`
     * @throws ClassCastException if the instance is not `PngExportFormat`
     */
    public PngExportFormat getPngExportFormat() throws ClassCastException {
        return (PngExportFormat)super.getActualInstance();
    }

    /**
     * Get the actual instance of `PptxExportFormat`. If the actual instance is not `PptxExportFormat`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `PptxExportFormat`
     * @throws ClassCastException if the instance is not `PptxExportFormat`
     */
    public PptxExportFormat getPptxExportFormat() throws ClassCastException {
        return (PptxExportFormat)super.getActualInstance();
    }

    /**
     * Get the actual instance of `GifExportFormat`. If the actual instance is not `GifExportFormat`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `GifExportFormat`
     * @throws ClassCastException if the instance is not `GifExportFormat`
     */
    public GifExportFormat getGifExportFormat() throws ClassCastException {
        return (GifExportFormat)super.getActualInstance();
    }

    /**
     * Get the actual instance of `Mp4ExportFormat`. If the actual instance is not `Mp4ExportFormat`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `Mp4ExportFormat`
     * @throws ClassCastException if the instance is not `Mp4ExportFormat`
     */
    public Mp4ExportFormat getMp4ExportFormat() throws ClassCastException {
        return (Mp4ExportFormat)super.getActualInstance();
    }

    /**
     * Validates the JSON Element and throws an exception if issues found
     *
     * @param jsonElement JSON Element
     * @throws IOException if the JSON Element is invalid with respect to ExportFormat
     */
    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
        // validate oneOf schemas one by one
        int validCount = 0;
        ArrayList<String> errorMessages = new ArrayList<>();
        // validate the json string with PdfExportFormat
        try {
            PdfExportFormat.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for PdfExportFormat failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with JpgExportFormat
        try {
            JpgExportFormat.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for JpgExportFormat failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with PngExportFormat
        try {
            PngExportFormat.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for PngExportFormat failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with PptxExportFormat
        try {
            PptxExportFormat.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for PptxExportFormat failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with GifExportFormat
        try {
            GifExportFormat.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for GifExportFormat failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with Mp4ExportFormat
        try {
            Mp4ExportFormat.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for Mp4ExportFormat failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        if (validCount != 1) {
            throw new IOException(String.format("The JSON string is invalid for ExportFormat with oneOf schemas: GifExportFormat, JpgExportFormat, Mp4ExportFormat, PdfExportFormat, PngExportFormat, PptxExportFormat. %d class(es) match the result, expected 1. Detailed failure message for oneOf schemas: %s. JSON: %s", validCount, errorMessages, jsonElement.toString()));
        }
    }

    /**
     * Create an instance of ExportFormat given an JSON string
     *
     * @param jsonString JSON string
     * @return An instance of ExportFormat
     * @throws IOException if the JSON string is invalid with respect to ExportFormat
     */
    public static ExportFormat fromJson(String jsonString) throws IOException {
        return JSON.getGson().fromJson(jsonString, ExportFormat.class);
    }

    /**
     * Convert an instance of ExportFormat to an JSON string
     *
     * @return JSON string
     */
    public String toJson() {
        return JSON.getGson().toJson(this);
    }
}

