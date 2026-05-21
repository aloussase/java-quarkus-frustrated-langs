package net.frustratedfunctor;

import io.quarkus.logging.Log;
import org.jboss.resteasy.reactive.RestResponse;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;

final public class ExceptionMappers {
    @ServerExceptionMapper
    public RestResponse<Void> mapException(InvalidWordException ex) {
        Log.info("Got bad word");
        return RestResponse.status(400);
    }
}
