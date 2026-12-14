package com.checkout.components.rememberme.model.authentication;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import com.checkout.components.interfaces.model.rememberme.HintType;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/rememberme/model/authentication/CreateHintRequestJsonAdapter;", "LIg/r;", "Lcom/checkout/components/rememberme/model/authentication/CreateHintRequest;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CreateHintRequestJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f26419o;

    /* renamed from: p, reason: collision with root package name */
    public final r f26420p;

    /* renamed from: q, reason: collision with root package name */
    public volatile Constructor f26421q;

    public CreateHintRequestJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("type", "email", "phone", "country_code");
        u uVar = u.f50854a;
        this.f26419o = moshi.b(HintType.class, uVar, "type");
        this.f26420p = moshi.b(String.class, uVar, "email");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        HintType hintType = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        int i10 = -1;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0) {
                hintType = (HintType) this.f26419o.fromJson(reader);
                if (hintType == null) {
                    throw f.m("type", "type", reader);
                }
            } else if (h6 == 1) {
                str = (String) this.f26420p.fromJson(reader);
                i10 &= -3;
            } else if (h6 == 2) {
                str2 = (String) this.f26420p.fromJson(reader);
                i10 &= -5;
            } else if (h6 == 3) {
                str3 = (String) this.f26420p.fromJson(reader);
                i10 &= -9;
            }
        }
        reader.F();
        if (i10 == -15) {
            if (hintType != null) {
                return new CreateHintRequest(hintType, str, str2, str3);
            }
            throw f.g("type", "type", reader);
        }
        Constructor constructor = this.f26421q;
        if (constructor == null) {
            constructor = CreateHintRequest.class.getDeclaredConstructor(HintType.class, String.class, String.class, String.class, Integer.TYPE, f.f9238c);
            this.f26421q = constructor;
            Intrinsics.c(constructor, "also(...)");
        }
        if (hintType == null) {
            throw f.g("type", "type", reader);
        }
        Object newInstance = constructor.newInstance(hintType, str, str2, str3, Integer.valueOf(i10), null);
        Intrinsics.c(newInstance, "newInstance(...)");
        return (CreateHintRequest) newInstance;
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        CreateHintRequest createHintRequest = (CreateHintRequest) obj;
        Intrinsics.d(writer, "writer");
        if (createHintRequest == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("type");
        this.f26419o.toJson(writer, createHintRequest.f26415a);
        writer.g("email");
        String str = createHintRequest.f26416b;
        r rVar = this.f26420p;
        rVar.toJson(writer, str);
        writer.g("phone");
        rVar.toJson(writer, createHintRequest.f26417c);
        writer.g("country_code");
        rVar.toJson(writer, createHintRequest.countryCode);
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(39, "GeneratedJsonAdapter(CreateHintRequest)");
    }
}
