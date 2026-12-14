package com.checkout.components.insight.data.dto;

import Ig.E;
import Ig.M;
import Ig.S;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import com.checkout.components.insight.data.dto.ErrorDetails;
import java.lang.reflect.Constructor;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/insight/data/dto/ErrorDetails_DetailsJsonAdapter;", "LIg/r;", "Lcom/checkout/components/insight/data/dto/ErrorDetails$Details;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "insight_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ErrorDetails_DetailsJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25897o;

    /* renamed from: p, reason: collision with root package name */
    public final r f25898p;

    /* renamed from: q, reason: collision with root package name */
    public final r f25899q;

    /* renamed from: r, reason: collision with root package name */
    public volatile Constructor f25900r;

    public ErrorDetails_DetailsJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("type", "request_error_codes", "request_id", "status");
        u uVar = u.f50854a;
        this.f25897o = moshi.b(String.class, uVar, "type");
        this.f25898p = moshi.b(S.f(List.class, String.class), uVar, "requestErrorCodes");
        this.f25899q = moshi.b(Integer.class, uVar, "status");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        String str = null;
        List list = null;
        String str2 = null;
        Integer num = null;
        int i10 = -1;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0) {
                str = (String) this.f25897o.fromJson(reader);
                i10 &= -2;
            } else if (h6 == 1) {
                list = (List) this.f25898p.fromJson(reader);
                i10 &= -3;
            } else if (h6 == 2) {
                str2 = (String) this.f25897o.fromJson(reader);
                i10 &= -5;
            } else if (h6 == 3) {
                num = (Integer) this.f25899q.fromJson(reader);
                i10 &= -9;
            }
        }
        reader.F();
        if (i10 == -16) {
            return new ErrorDetails.Details(str, list, str2, num);
        }
        Constructor constructor = this.f25900r;
        if (constructor == null) {
            constructor = ErrorDetails.Details.class.getDeclaredConstructor(String.class, List.class, String.class, Integer.class, Integer.TYPE, f.f9238c);
            this.f25900r = constructor;
            Intrinsics.c(constructor, "also(...)");
        }
        Object newInstance = constructor.newInstance(str, list, str2, num, Integer.valueOf(i10), null);
        Intrinsics.c(newInstance, "newInstance(...)");
        return (ErrorDetails.Details) newInstance;
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        ErrorDetails.Details details = (ErrorDetails.Details) obj;
        Intrinsics.d(writer, "writer");
        if (details == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("type");
        String str = details.f25889a;
        r rVar = this.f25897o;
        rVar.toJson(writer, str);
        writer.g("request_error_codes");
        this.f25898p.toJson(writer, details.requestErrorCodes);
        writer.g("request_id");
        rVar.toJson(writer, details.requestId);
        writer.g("status");
        this.f25899q.toJson(writer, details.f25892d);
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(42, "GeneratedJsonAdapter(ErrorDetails.Details)");
    }
}
