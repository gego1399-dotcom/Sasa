package com.checkout.components.rememberme.model.authentication;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/rememberme/model/authentication/CreateChallengeRequestBodyJsonAdapter;", "LIg/r;", "Lcom/checkout/components/rememberme/model/authentication/CreateChallengeRequestBody;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CreateChallengeRequestBodyJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f26405o;

    /* renamed from: p, reason: collision with root package name */
    public final r f26406p;

    /* renamed from: q, reason: collision with root package name */
    public final r f26407q;

    /* renamed from: r, reason: collision with root package name */
    public volatile Constructor f26408r;

    public CreateChallengeRequestBodyJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("type", "merchant", "email", "phone", "country_code", "hint", "ordinal");
        u uVar = u.f50854a;
        this.f26405o = moshi.b(String.class, uVar, "type");
        this.f26406p = moshi.b(String.class, uVar, "email");
        this.f26407q = moshi.b(Integer.class, uVar, "ordinal");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        int i10 = -1;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        Integer num = null;
        while (reader.hasNext()) {
            switch (reader.h(this.n)) {
                case -1:
                    reader.j();
                    reader.N();
                    break;
                case 0:
                    str = (String) this.f26405o.fromJson(reader);
                    if (str == null) {
                        throw f.m("type", "type", reader);
                    }
                    break;
                case 1:
                    str2 = (String) this.f26405o.fromJson(reader);
                    if (str2 == null) {
                        throw f.m("merchant", "merchant", reader);
                    }
                    break;
                case 2:
                    str3 = (String) this.f26406p.fromJson(reader);
                    i10 &= -5;
                    break;
                case 3:
                    str4 = (String) this.f26406p.fromJson(reader);
                    i10 &= -9;
                    break;
                case 4:
                    str5 = (String) this.f26406p.fromJson(reader);
                    i10 &= -17;
                    break;
                case 5:
                    str6 = (String) this.f26406p.fromJson(reader);
                    i10 &= -33;
                    break;
                case 6:
                    num = (Integer) this.f26407q.fromJson(reader);
                    i10 &= -65;
                    break;
            }
        }
        reader.F();
        if (i10 == -125) {
            Integer num2 = num;
            String str7 = str6;
            String str8 = str5;
            String str9 = str4;
            String str10 = str3;
            String str11 = str2;
            String str12 = str;
            if (str12 == null) {
                throw f.g("type", "type", reader);
            }
            if (str11 != null) {
                return new CreateChallengeRequestBody(str12, str11, str10, str9, str8, str7, num2);
            }
            throw f.g("merchant", "merchant", reader);
        }
        Integer num3 = num;
        String str13 = str6;
        String str14 = str5;
        String str15 = str4;
        String str16 = str3;
        String str17 = str2;
        String str18 = str;
        Constructor constructor = this.f26408r;
        if (constructor == null) {
            constructor = CreateChallengeRequestBody.class.getDeclaredConstructor(String.class, String.class, String.class, String.class, String.class, String.class, Integer.class, Integer.TYPE, f.f9238c);
            this.f26408r = constructor;
            Intrinsics.c(constructor, "also(...)");
        }
        Constructor constructor2 = constructor;
        if (str18 == null) {
            throw f.g("type", "type", reader);
        }
        if (str17 == null) {
            throw f.g("merchant", "merchant", reader);
        }
        Object newInstance = constructor2.newInstance(str18, str17, str16, str15, str14, str13, num3, Integer.valueOf(i10), null);
        Intrinsics.c(newInstance, "newInstance(...)");
        return (CreateChallengeRequestBody) newInstance;
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        CreateChallengeRequestBody createChallengeRequestBody = (CreateChallengeRequestBody) obj;
        Intrinsics.d(writer, "writer");
        if (createChallengeRequestBody == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("type");
        String str = createChallengeRequestBody.type;
        r rVar = this.f26405o;
        rVar.toJson(writer, str);
        writer.g("merchant");
        rVar.toJson(writer, createChallengeRequestBody.f26399b);
        writer.g("email");
        String str2 = createChallengeRequestBody.f26400c;
        r rVar2 = this.f26406p;
        rVar2.toJson(writer, str2);
        writer.g("phone");
        rVar2.toJson(writer, createChallengeRequestBody.f26401d);
        writer.g("country_code");
        rVar2.toJson(writer, createChallengeRequestBody.countryCode);
        writer.g("hint");
        rVar2.toJson(writer, createChallengeRequestBody.f26403f);
        writer.g("ordinal");
        this.f26407q.toJson(writer, createChallengeRequestBody.f26404g);
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(48, "GeneratedJsonAdapter(CreateChallengeRequestBody)");
    }
}
