package generated.api;

import generated.support.Generated;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.Query;
import io.micronaut.http.annotation.Status;

@Generated(value = "openapi-processor-micronaut", version = "test")
public interface EndpointApi {

    @Status(HttpStatus.NO_CONTENT)
    @Query(uri = "/endpoint")
    void queryEndpoint();

}
