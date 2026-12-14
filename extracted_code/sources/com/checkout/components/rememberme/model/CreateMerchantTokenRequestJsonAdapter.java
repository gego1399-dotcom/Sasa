package com.checkout.components.rememberme.model;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/rememberme/model/CreateMerchantTokenRequestJsonAdapter;", "LIg/r;", "Lcom/checkout/components/rememberme/model/CreateMerchantTokenRequest;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CreateMerchantTokenRequestJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f26356o;

    public CreateMerchantTokenRequestJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("merchant_public_key");
        this.f26356o = moshi.b(String.class, u.f50854a, "publicKey");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        String str = null;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0 && (str = (String) this.f26356o.fromJson(reader)) == null) {
                throw Kg.f.m("publicKey", "merchant_public_key", reader);
            }
        }
        reader.F();
        if (str != null) {
            return new CreateMerchantTokenRequest(str);
        }
        throw Kg.f.g("publicKey", "merchant_public_key", reader);
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        CreateMerchantTokenRequest createMerchantTokenRequest = (CreateMerchantTokenRequest) obj;
        Intrinsics.d(writer, "writer");
        if (createMerchantTokenRequest == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("merchant_public_key");
        this.f26356o.toJson(writer, createMerchantTokenRequest.publicKey);
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(48, "GeneratedJsonAdapter(CreateMerchantTokenRequest)");
    }
}
