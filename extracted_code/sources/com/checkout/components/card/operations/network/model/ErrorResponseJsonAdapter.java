package com.checkout.components.card.operations.network.model;

import Ig.E;
import Ig.M;
import Ig.S;
import Ig.r;
import Ig.w;
import Ig.y;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/card/operations/network/model/ErrorResponseJsonAdapter;", "LIg/r;", "Lcom/checkout/components/card/operations/network/model/ErrorResponse;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "card_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ErrorResponseJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25679o;

    /* renamed from: p, reason: collision with root package name */
    public final r f25680p;

    public ErrorResponseJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("request_id", "error_type", "error_codes");
        u uVar = u.f50854a;
        this.f25679o = moshi.b(String.class, uVar, "requestId");
        this.f25680p = moshi.b(S.f(List.class, String.class), uVar, "errorCodes");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        String str = null;
        String str2 = null;
        List list = null;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 != -1) {
                r rVar = this.f25679o;
                if (h6 == 0) {
                    str = (String) rVar.fromJson(reader);
                } else if (h6 == 1) {
                    str2 = (String) rVar.fromJson(reader);
                } else if (h6 == 2) {
                    list = (List) this.f25680p.fromJson(reader);
                }
            } else {
                reader.j();
                reader.N();
            }
        }
        reader.F();
        return new ErrorResponse(str, str2, list);
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        ErrorResponse errorResponse = (ErrorResponse) obj;
        Intrinsics.d(writer, "writer");
        if (errorResponse == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("request_id");
        String str = errorResponse.requestId;
        r rVar = this.f25679o;
        rVar.toJson(writer, str);
        writer.g("error_type");
        rVar.toJson(writer, errorResponse.errorType);
        writer.g("error_codes");
        this.f25680p.toJson(writer, errorResponse.errorCodes);
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(35, "GeneratedJsonAdapter(ErrorResponse)");
    }
}
