package com.checkout.components.interfaces.model;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/checkout/components/interfaces/model/PhoneNetworkEntityJsonAdapter;", "LIg/r;", "Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "", "toString", "()Ljava/lang/String;", "LIg/y;", "reader", "fromJson", "(LIg/y;)Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;", "LIg/E;", "writer", "value_", "", "toJson", "(LIg/E;Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;)V", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PhoneNetworkEntityJsonAdapter extends r {
    public static final int $stable = 8;

    /* renamed from: a, reason: collision with root package name */
    private final w f26076a;

    /* renamed from: b, reason: collision with root package name */
    private final r f26077b;

    public PhoneNetworkEntityJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.f26076a = w.a("country_code", "number");
        this.f26077b = moshi.b(String.class, u.f50854a, "countryCode");
    }

    public final String toString() {
        return AbstractC4307q.f(40, "GeneratedJsonAdapter(PhoneNetworkEntity)");
    }

    @Override // Ig.r
    public final PhoneNetworkEntity fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        String str = null;
        String str2 = null;
        while (reader.hasNext()) {
            int h6 = reader.h(this.f26076a);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0) {
                str = (String) this.f26077b.fromJson(reader);
                if (str == null) {
                    throw f.m("countryCode", "country_code", reader);
                }
            } else if (h6 == 1 && (str2 = (String) this.f26077b.fromJson(reader)) == null) {
                throw f.m("number", "number", reader);
            }
        }
        reader.F();
        if (str == null) {
            throw f.g("countryCode", "country_code", reader);
        }
        if (str2 != null) {
            return new PhoneNetworkEntity(str, str2);
        }
        throw f.g("number", "number", reader);
    }

    @Override // Ig.r
    public final void toJson(E writer, PhoneNetworkEntity value_) {
        Intrinsics.d(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("country_code");
        this.f26077b.toJson(writer, value_.getCountryCode());
        writer.g("number");
        this.f26077b.toJson(writer, value_.getNumber());
        writer.e();
    }
}
