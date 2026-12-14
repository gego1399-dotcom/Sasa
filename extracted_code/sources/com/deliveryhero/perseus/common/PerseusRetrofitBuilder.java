package com.deliveryhero.perseus.common;

import Em.X;
import Em.Y;
import Fm.a;
import Gl.A;
import Gl.t;
import Gl.v;
import Gl.z;
import com.deliveryhero.perseus.common.internal.PerseusEndpointUrl;
import com.google.gson.i;
import com.google.gson.j;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/deliveryhero/perseus/common/PerseusRetrofitBuilder;", "", "", "endpoint", "", "LGl/v;", "interceptors", "<init>", "(Ljava/lang/String;Ljava/util/Set;)V", "", "LGl/A;", "createHttpClient", "(Ljava/util/Collection;)LGl/A;", "LEm/Y;", "build", "()LEm/Y;", "(Ljava/lang/String;)LEm/Y;", "Ljava/lang/String;", "Ljava/util/Set;", "Companion", "perseus.common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public class PerseusRetrofitBuilder {
    public static final String DATE_FORMAT_DATE_TIME = "yyyy-MM-dd HH:mm:ss";
    private final String endpoint;
    private final Set<v> interceptors;

    /* JADX WARN: Multi-variable type inference failed */
    public PerseusRetrofitBuilder(String endpoint, Set<? extends v> interceptors) {
        Intrinsics.d(endpoint, "endpoint");
        Intrinsics.d(interceptors, "interceptors");
        this.endpoint = endpoint;
        this.interceptors = interceptors;
    }

    private final A createHttpClient(Collection<? extends v> interceptors) {
        z zVar = new z();
        Iterator<T> it = interceptors.iterator();
        while (it.hasNext()) {
            zVar.a((v) it.next());
        }
        return new A(zVar);
    }

    public final Y build() {
        return build(this.endpoint);
    }

    public Y build(String endpoint) {
        Intrinsics.d(endpoint, "endpoint");
        j jVar = new j();
        jVar.f33334h = DATE_FORMAT_DATE_TIME;
        i a2 = jVar.a();
        t retrofitBaseUrl = PerseusEndpointUrl.INSTANCE.retrofitBaseUrl(endpoint);
        X x10 = new X(0);
        x10.d(retrofitBaseUrl);
        A createHttpClient = createHttpClient(this.interceptors);
        Objects.requireNonNull(createHttpClient, "client == null");
        x10.f4418b = createHttpClient;
        x10.a(new a(a2));
        return x10.f();
    }
}
