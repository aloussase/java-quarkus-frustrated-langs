package net.frustratedfunctor;

import io.quarkus.logging.Log;
import org.jboss.resteasy.reactive.RestResponse;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;

final public class ExceptionMappers {
    @ServerExceptionMapper
    public RestResponse<Void> mapException(InvalidWordException ex) {
        Log.infof("Got bad word: %s", ex.getMessage());
        return RestResponse.status(400);
    }
}
