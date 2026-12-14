package com.checkout.components.interfaces.model.paymentsession;

import Ig.E;
import Ig.M;
import Ig.S;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/checkout/components/interfaces/model/paymentsession/CardParametersJsonAdapter;", "LIg/r;", "Lcom/checkout/components/interfaces/model/paymentsession/CardParameters;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "", "toString", "()Ljava/lang/String;", "LIg/y;", "reader", "fromJson", "(LIg/y;)Lcom/checkout/components/interfaces/model/paymentsession/CardParameters;", "LIg/E;", "writer", "value_", "", "toJson", "(LIg/E;Lcom/checkout/components/interfaces/model/paymentsession/CardParameters;)V", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CardParametersJsonAdapter extends r {
    public static final int $stable = 8;

    /* renamed from: a, reason: collision with root package name */
    private final w f26152a;

    /* renamed from: b, reason: collision with root package name */
    private final r f26153b;

    public CardParametersJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.f26152a = w.a("allowed_auth_methods", "allowed_card_networks");
        this.f26153b = moshi.b(S.f(List.class, String.class), u.f50854a, "allowedAuthMethods");
    }

    public final String toString() {
        return AbstractC4307q.f(36, "GeneratedJsonAdapter(CardParameters)");
    }

    @Override // Ig.r
    public final CardParameters fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        List list = null;
        List list2 = null;
        while (reader.hasNext()) {
            int h6 = reader.h(this.f26152a);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0) {
                list = (List) this.f26153b.fromJson(reader);
                if (list == null) {
                    throw f.m("allowedAuthMethods", "allowed_auth_methods", reader);
                }
            } else if (h6 == 1 && (list2 = (List) this.f26153b.fromJson(reader)) == null) {
                throw f.m("allowedCardNetworks", "allowed_card_networks", reader);
            }
        }
        reader.F();
        if (list == null) {
            throw f.g("allowedAuthMethods", "allowed_auth_methods", reader);
        }
        if (list2 != null) {
            return new CardParameters(list, list2);
        }
        throw f.g("allowedCardNetworks", "allowed_card_networks", reader);
    }

    @Override // Ig.r
    public final void toJson(E writer, CardParameters value_) {
        Intrinsics.d(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("allowed_auth_methods");
        this.f26153b.toJson(writer, value_.getAllowedAuthMethods());
        writer.g("allowed_card_networks");
        this.f26153b.toJson(writer, value_.getAllowedCardNetworks());
        writer.e();
    }
}
