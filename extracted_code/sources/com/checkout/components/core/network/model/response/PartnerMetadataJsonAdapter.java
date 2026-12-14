package com.checkout.components.core.network.model.response;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/core/network/model/response/PartnerMetadataJsonAdapter;", "LIg/r;", "Lcom/checkout/components/core/network/model/response/PartnerMetadata;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PartnerMetadataJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25830o;

    /* renamed from: p, reason: collision with root package name */
    public volatile Constructor f25831p;

    public PartnerMetadataJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a(PerseusUserLocalDataStoreImpl.SESSION_ID_KEY, "client_token");
        this.f25830o = moshi.b(String.class, u.f50854a, "sessionId");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        String str = null;
        String str2 = null;
        int i10 = -1;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0) {
                str = (String) this.f25830o.fromJson(reader);
                i10 &= -2;
            } else if (h6 == 1) {
                str2 = (String) this.f25830o.fromJson(reader);
                i10 &= -3;
            }
        }
        reader.F();
        if (i10 == -4) {
            return new PartnerMetadata(str, str2);
        }
        Constructor constructor = this.f25831p;
        if (constructor == null) {
            constructor = PartnerMetadata.class.getDeclaredConstructor(String.class, String.class, Integer.TYPE, f.f9238c);
            this.f25831p = constructor;
            Intrinsics.c(constructor, "also(...)");
        }
        Object newInstance = constructor.newInstance(str, str2, Integer.valueOf(i10), null);
        Intrinsics.c(newInstance, "newInstance(...)");
        return (PartnerMetadata) newInstance;
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        PartnerMetadata partnerMetadata = (PartnerMetadata) obj;
        Intrinsics.d(writer, "writer");
        if (partnerMetadata == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g(PerseusUserLocalDataStoreImpl.SESSION_ID_KEY);
        String str = partnerMetadata.sessionId;
        r rVar = this.f25830o;
        rVar.toJson(writer, str);
        writer.g("client_token");
        rVar.toJson(writer, partnerMetadata.clientToken);
        writer.e();
    }

    public final String toString() {
        return V7.y.a(37, "GeneratedJsonAdapter(PartnerMetadata)");
    }
}
