package com.checkout.components.interfaces.model;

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

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntityJsonAdapter;", "LIg/r;", "Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "", "toString", "()Ljava/lang/String;", "LIg/y;", "reader", "fromJson", "(LIg/y;)Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;", "LIg/E;", "writer", "value_", "", "toJson", "(LIg/E;Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;)V", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BillingAddressNetworkEntityJsonAdapter extends r {
    public static final int $stable = 8;

    /* renamed from: a, reason: collision with root package name */
    private final w f26005a;

    /* renamed from: b, reason: collision with root package name */
    private final r f26006b;

    /* renamed from: c, reason: collision with root package name */
    private volatile Constructor f26007c;

    public BillingAddressNetworkEntityJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.f26005a = w.a("address_line1", "address_line2", "city", "state", "zip", "country");
        this.f26006b = moshi.b(String.class, u.f50854a, "addressLine1");
    }

    public final String toString() {
        return AbstractC4307q.f(49, "GeneratedJsonAdapter(BillingAddressNetworkEntity)");
    }

    @Override // Ig.r
    public final BillingAddressNetworkEntity fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        int i10 = -1;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        while (reader.hasNext()) {
            switch (reader.h(this.f26005a)) {
                case -1:
                    reader.j();
                    reader.N();
                    break;
                case 0:
                    str = (String) this.f26006b.fromJson(reader);
                    i10 &= -2;
                    break;
                case 1:
                    str2 = (String) this.f26006b.fromJson(reader);
                    i10 &= -3;
                    break;
                case 2:
                    str3 = (String) this.f26006b.fromJson(reader);
                    i10 &= -5;
                    break;
                case 3:
                    str4 = (String) this.f26006b.fromJson(reader);
                    i10 &= -9;
                    break;
                case 4:
                    str5 = (String) this.f26006b.fromJson(reader);
                    i10 &= -17;
                    break;
                case 5:
                    str6 = (String) this.f26006b.fromJson(reader);
                    i10 &= -33;
                    break;
            }
        }
        reader.F();
        if (i10 == -64) {
            String str7 = str6;
            String str8 = str5;
            String str9 = str4;
            return new BillingAddressNetworkEntity(str, str2, str3, str9, str8, str7);
        }
        String str10 = str6;
        String str11 = str5;
        String str12 = str4;
        String str13 = str3;
        String str14 = str2;
        String str15 = str;
        Constructor constructor = this.f26007c;
        if (constructor == null) {
            constructor = BillingAddressNetworkEntity.class.getDeclaredConstructor(String.class, String.class, String.class, String.class, String.class, String.class, Integer.TYPE, f.f9238c);
            this.f26007c = constructor;
            Intrinsics.c(constructor, "also(...)");
        }
        Object newInstance = constructor.newInstance(str15, str14, str13, str12, str11, str10, Integer.valueOf(i10), null);
        Intrinsics.c(newInstance, "newInstance(...)");
        return (BillingAddressNetworkEntity) newInstance;
    }

    @Override // Ig.r
    public final void toJson(E writer, BillingAddressNetworkEntity value_) {
        Intrinsics.d(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("address_line1");
        this.f26006b.toJson(writer, value_.getAddressLine1());
        writer.g("address_line2");
        this.f26006b.toJson(writer, value_.getAddressLine2());
        writer.g("city");
        this.f26006b.toJson(writer, value_.getCity());
        writer.g("state");
        this.f26006b.toJson(writer, value_.getState());
        writer.g("zip");
        this.f26006b.toJson(writer, value_.getZip());
        writer.g("country");
        this.f26006b.toJson(writer, value_.getCountry());
        writer.e();
    }
}
