package com.checkout.components.insight.data.dto;

import Ig.E;
import Ig.M;
import Ig.S;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.d;
import Kg.f;
import java.lang.reflect.Constructor;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/insight/data/dto/PropertiesJsonAdapter;", "LIg/r;", "Lcom/checkout/components/insight/data/dto/Properties;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "insight_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PropertiesJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25963o;

    /* renamed from: p, reason: collision with root package name */
    public final r f25964p;

    /* renamed from: q, reason: collision with root package name */
    public final r f25965q;

    /* renamed from: r, reason: collision with root package name */
    public volatile Constructor f25966r;

    public PropertiesJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("appearance", "component_callbacks", "locale", "translations", "feature_flags_enabled", "experiments", "integration_domain", "url", "method", "component_name", "payment_method_name", "action_type", "renderer", "payment_id", "result", "name");
        d f6 = S.f(Map.class, String.class, Object.class);
        u uVar = u.f50854a;
        this.f25963o = moshi.b(f6, uVar, "appearance");
        this.f25964p = moshi.b(String.class, uVar, "locale");
        this.f25965q = moshi.b(S.f(List.class, String.class), uVar, "featureFlagsEnabled");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        int i10;
        Intrinsics.d(reader, "reader");
        reader.D();
        int i11 = -1;
        Map map = null;
        Map map2 = null;
        String str = null;
        Map map3 = null;
        List list = null;
        Map map4 = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        while (reader.hasNext()) {
            switch (reader.h(this.n)) {
                case -1:
                    reader.j();
                    reader.N();
                    continue;
                case 0:
                    i10 = -2;
                    map = (Map) this.f25963o.fromJson(reader);
                    break;
                case 1:
                    i10 = -3;
                    map2 = (Map) this.f25963o.fromJson(reader);
                    break;
                case 2:
                    i10 = -5;
                    str = (String) this.f25964p.fromJson(reader);
                    break;
                case 3:
                    i10 = -9;
                    map3 = (Map) this.f25963o.fromJson(reader);
                    break;
                case 4:
                    i10 = -17;
                    list = (List) this.f25965q.fromJson(reader);
                    break;
                case 5:
                    i10 = -33;
                    map4 = (Map) this.f25963o.fromJson(reader);
                    break;
                case 6:
                    i10 = -65;
                    str2 = (String) this.f25964p.fromJson(reader);
                    break;
                case 7:
                    i10 = -129;
                    str3 = (String) this.f25964p.fromJson(reader);
                    break;
                case 8:
                    i10 = -257;
                    str4 = (String) this.f25964p.fromJson(reader);
                    break;
                case 9:
                    i10 = -513;
                    str5 = (String) this.f25964p.fromJson(reader);
                    break;
                case 10:
                    i10 = -1025;
                    str6 = (String) this.f25964p.fromJson(reader);
                    break;
                case 11:
                    i10 = -2049;
                    str7 = (String) this.f25964p.fromJson(reader);
                    break;
                case 12:
                    i10 = -4097;
                    str8 = (String) this.f25964p.fromJson(reader);
                    break;
                case 13:
                    i10 = -8193;
                    str9 = (String) this.f25964p.fromJson(reader);
                    break;
                case 14:
                    i10 = -16385;
                    str10 = (String) this.f25964p.fromJson(reader);
                    break;
                case 15:
                    i10 = -32769;
                    str11 = (String) this.f25964p.fromJson(reader);
                    break;
            }
            i11 &= i10;
        }
        reader.F();
        if (i11 == -65536) {
            String str12 = str4;
            String str13 = str3;
            String str14 = str2;
            Map map5 = map4;
            List list2 = list;
            Map map6 = map3;
            return new Properties(map, map2, str, map6, list2, map5, str14, str13, str12, str5, str6, str7, str8, str9, str10, str11);
        }
        String str15 = str4;
        String str16 = str3;
        String str17 = str2;
        Map map7 = map4;
        List list3 = list;
        Map map8 = map3;
        String str18 = str;
        Map map9 = map2;
        Map map10 = map;
        Constructor constructor = this.f25966r;
        if (constructor == null) {
            constructor = Properties.class.getDeclaredConstructor(Map.class, Map.class, String.class, Map.class, List.class, Map.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, Integer.TYPE, f.f9238c);
            this.f25966r = constructor;
            Intrinsics.c(constructor, "also(...)");
        }
        Object newInstance = constructor.newInstance(map10, map9, str18, map8, list3, map7, str17, str16, str15, str5, str6, str7, str8, str9, str10, str11, Integer.valueOf(i11), null);
        Intrinsics.c(newInstance, "newInstance(...)");
        return (Properties) newInstance;
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        Properties properties = (Properties) obj;
        Intrinsics.d(writer, "writer");
        if (properties == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("appearance");
        Map map = properties.f25949a;
        r rVar = this.f25963o;
        rVar.toJson(writer, map);
        writer.g("component_callbacks");
        rVar.toJson(writer, properties.componentCallbacks);
        writer.g("locale");
        String str = properties.f25951c;
        r rVar2 = this.f25964p;
        rVar2.toJson(writer, str);
        writer.g("translations");
        rVar.toJson(writer, properties.f25952d);
        writer.g("feature_flags_enabled");
        this.f25965q.toJson(writer, properties.featureFlagsEnabled);
        writer.g("experiments");
        rVar.toJson(writer, properties.f25954f);
        writer.g("integration_domain");
        rVar2.toJson(writer, properties.integrationDomain);
        writer.g("url");
        rVar2.toJson(writer, properties.f25956h);
        writer.g("method");
        rVar2.toJson(writer, properties.f25957i);
        writer.g("component_name");
        rVar2.toJson(writer, properties.componentName);
        writer.g("payment_method_name");
        rVar2.toJson(writer, properties.paymentMethodName);
        writer.g("action_type");
        rVar2.toJson(writer, properties.actionType);
        writer.g("renderer");
        rVar2.toJson(writer, properties.m);
        writer.g("payment_id");
        rVar2.toJson(writer, properties.paymentId);
        writer.g("result");
        rVar2.toJson(writer, properties.f25961o);
        writer.g("name");
        rVar2.toJson(writer, properties.f25962p);
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(32, "GeneratedJsonAdapter(Properties)");
    }
}
