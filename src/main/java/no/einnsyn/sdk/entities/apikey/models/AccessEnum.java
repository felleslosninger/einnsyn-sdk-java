// Auto-generated from our API specification
// https://github.com/felleslosninger/einnsyn-api-spec

package no.einnsyn.sdk.entities.apikey.models;

import com.google.gson.annotations.SerializedName;

public enum AccessEnum {
  @SerializedName("write")
  WRITE("write"),
  @SerializedName("public")
  PUBLIC("public");

  private final String value;

  AccessEnum(String value) {
    this.value = value;
  }

  @Override
  public String toString() {
    return value;
  }

  public String toJson() {
    return value;
  }

  public static AccessEnum fromValue(String value) {
    value = value.trim().toLowerCase();
    for (AccessEnum val : AccessEnum.values()) {
      if (val.value.toLowerCase().equals(value)) {
        return val;
      }
    }
    throw new IllegalArgumentException("Unknown value: " + value);
  }
}
