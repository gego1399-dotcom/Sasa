package com.checkout.components.interfaces.model.paymentsession;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import io.sentry.protocol.User;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/checkout/components/interfaces/model/paymentsession/MerchantJsonAdapter;", "LIg/r;", "Lcom/checkout/components/interfaces/model/paymentsession/Merchant;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "", "toString", "()Ljava/lang/String;", "LIg/y;", "reader", "fromJson", "(LIg/y;)Lcom/checkout/components/interfaces/model/paymentsession/Merchant;", "LIg/E;", "writer", "value_", "", "toJson", "(LIg/E;Lcom/checkout/components/interfaces/model/paymentsession/Merchant;)V", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MerchantJsonAdapter extends r {
    public static final int $stable = 8;

    /* renamed from: a, reason: collision with root package name */
    private final w f26160a;

    /* renamed from: b, reason: collision with root package name */
    private final r f26161b;

    public MerchantJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.f26160a = w.a(User.JsonKeys.ID, "name", "origin");
        this.f26161b = moshi.b(String.class, u.f50854a, User.JsonKeys.ID);
    }

    public final String toString() {
        return AbstractC4307q.f(30, "GeneratedJsonAdapter(Merchant)");
    }

    @Override // Ig.r
    public final Merchant fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        String str = null;
        String str2 = null;
        String str3 = null;
        while (reader.hasNext()) {
            int h6 = reader.h(this.f26160a);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0) {
                str = (String) this.f26161b.fromJson(reader);
                if (str == null) {
                    throw f.m(User.JsonKeys.ID, User.JsonKeys.ID, reader);
                }
            } else if (h6 == 1) {
                str2 = (String) this.f26161b.fromJson(reader);
                if (str2 == null) {
                    throw f.m("name", "name", reader);
                }
            } else if (h6 == 2 && (str3 = (String) this.f26161b.fromJson(reader)) == null) {
                throw f.m("origin", "origin", reader);
            }
        }
        reader.F();
        if (str == null) {
            throw f.g(User.JsonKeys.ID, User.JsonKeys.ID, reader);
        }
        if (str2 == null) {
            throw f.g("name", "name", reader);
        }
        if (str3 != null) {
            return new Merchant(str, str2, str3);
        }
        throw f.g("origin", "origin", reader);
    }

    @Override // Ig.r
    public final void toJson(E writer, Merchant value_) {
        Intrinsics.d(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g(User.JsonKeys.ID);
        this.f26161b.toJson(writer, value_.getId());
        writer.g("name");
        this.f26161b.toJson(writer, value_.getName());
        writer.g("origin");
        this.f26161b.toJson(writer, value_.getOrigin());
        writer.e();
    }
}
