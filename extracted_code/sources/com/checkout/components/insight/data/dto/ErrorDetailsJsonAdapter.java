package com.checkout.components.insight.data.dto;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import com.checkout.components.insight.data.dto.ErrorDetails;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/insight/data/dto/ErrorDetailsJsonAdapter;", "LIg/r;", "Lcom/checkout/components/insight/data/dto/ErrorDetails;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "insight_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ErrorDetailsJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25893o;

    /* renamed from: p, reason: collision with root package name */
    public final r f25894p;

    /* renamed from: q, reason: collision with root package name */
    public final r f25895q;

    /* renamed from: r, reason: collision with root package name */
    public volatile Constructor f25896r;

    public ErrorDetailsJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("name", "message", "stack", "details", "type");
        u uVar = u.f50854a;
        this.f25893o = moshi.b(String.class, uVar, "name");
        this.f25894p = moshi.b(String.class, uVar, "stack");
        this.f25895q = moshi.b(ErrorDetails.Details.class, uVar, "details");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        String str = null;
        String str2 = null;
        String str3 = null;
        ErrorDetails.Details details = null;
        String str4 = null;
        int i10 = -1;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0) {
                str = (String) this.f25893o.fromJson(reader);
                if (str == null) {
                    throw f.m("name", "name", reader);
                }
            } else if (h6 == 1) {
                str2 = (String) this.f25893o.fromJson(reader);
                if (str2 == null) {
                    throw f.m("message", "message", reader);
                }
            } else if (h6 == 2) {
                str3 = (String) this.f25894p.fromJson(reader);
            } else if (h6 == 3) {
                details = (ErrorDetails.Details) this.f25895q.fromJson(reader);
                i10 &= -9;
            } else if (h6 == 4) {
                str4 = (String) this.f25894p.fromJson(reader);
                i10 &= -17;
            }
        }
        reader.F();
        if (i10 == -25) {
            String str5 = str4;
            ErrorDetails.Details details2 = details;
            String str6 = str3;
            String str7 = str2;
            String str8 = str;
            if (str8 == null) {
                throw f.g("name", "name", reader);
            }
            if (str7 != null) {
                return new ErrorDetails(str8, str7, str6, details2, str5);
            }
            throw f.g("message", "message", reader);
        }
        String str9 = str4;
        ErrorDetails.Details details3 = details;
        String str10 = str3;
        String str11 = str2;
        String str12 = str;
        Constructor constructor = this.f25896r;
        if (constructor == null) {
            constructor = ErrorDetails.class.getDeclaredConstructor(String.class, String.class, String.class, ErrorDetails.Details.class, String.class, Integer.TYPE, f.f9238c);
            this.f25896r = constructor;
            Intrinsics.c(constructor, "also(...)");
        }
        if (str12 == null) {
            throw f.g("name", "name", reader);
        }
        if (str11 == null) {
            throw f.g("message", "message", reader);
        }
        Object newInstance = constructor.newInstance(str12, str11, str10, details3, str9, Integer.valueOf(i10), null);
        Intrinsics.c(newInstance, "newInstance(...)");
        return (ErrorDetails) newInstance;
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        ErrorDetails errorDetails = (ErrorDetails) obj;
        Intrinsics.d(writer, "writer");
        if (errorDetails == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("name");
        String str = errorDetails.f25884a;
        r rVar = this.f25893o;
        rVar.toJson(writer, str);
        writer.g("message");
        rVar.toJson(writer, errorDetails.f25885b);
        writer.g("stack");
        String str2 = errorDetails.f25886c;
        r rVar2 = this.f25894p;
        rVar2.toJson(writer, str2);
        writer.g("details");
        this.f25895q.toJson(writer, errorDetails.f25887d);
        writer.g("type");
        rVar2.toJson(writer, errorDetails.errorType);
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(34, "GeneratedJsonAdapter(ErrorDetails)");
    }
}
