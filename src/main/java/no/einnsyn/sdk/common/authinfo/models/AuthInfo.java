// Auto-generated from our API specification
// https://github.com/felleslosninger/einnsyn-api-spec

package no.einnsyn.sdk.common.authinfo.models;

import java.util.function.Function;

public class AuthInfo {
  protected final String entity = "AuthInfo";

  protected AuthTypeEnum authType;

  /**
   * What the request is authenticated as. `ApiKey` means an API key that acts as neither an Enhet
   * nor a Bruker, like a key with `public` access. `id` is then the id of the key.
   */
  protected TypeEnum type;

  protected String id;

  protected String orgnummer;

  protected String email;

  public AuthInfo() {
    super();
  }

  public String getEntity() {
    return entity;
  }

  public AuthTypeEnum getAuthType() {
    return authType;
  }

  /**
   * What the request is authenticated as. `ApiKey` means an API key that acts as neither an Enhet
   * nor a Bruker, like a key with `public` access. `id` is then the id of the key.
   */
  public TypeEnum getType() {
    return type;
  }

  public String getId() {
    return id;
  }

  public String getOrgnummer() {
    return orgnummer;
  }

  public String getEmail() {
    return email;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static AuthInfo of(Function<Builder, Builder> builderFunction) {
    return builderFunction.apply(new Builder()).build();
  }

  public static class Builder {

    public AuthInfo build() {
      return new AuthInfo();
    }
  }
}
