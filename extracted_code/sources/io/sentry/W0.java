package io.sentry;

import io.sentry.SentryBaseEvent;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class W0 implements P {

    /* renamed from: a, reason: collision with root package name */
    public final String f48051a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f48052b;

    /* renamed from: c, reason: collision with root package name */
    public final String f48053c;

    /* renamed from: d, reason: collision with root package name */
    public final String f48054d;

    /* renamed from: e, reason: collision with root package name */
    public final EnumC3853e1 f48055e;

    /* renamed from: f, reason: collision with root package name */
    public final int f48056f;

    /* renamed from: g, reason: collision with root package name */
    public final Callable f48057g;

    /* renamed from: h, reason: collision with root package name */
    public final String f48058h;

    /* renamed from: i, reason: collision with root package name */
    public final Callable f48059i;

    /* renamed from: j, reason: collision with root package name */
    public HashMap f48060j;

    public W0(EnumC3853e1 enumC3853e1, int i10, Callable callable, String str, String str2, String str3, String str4, Integer num, Callable callable2) {
        io.sentry.util.a.p(enumC3853e1, "type is required");
        this.f48055e = enumC3853e1;
        this.f48051a = str;
        this.f48056f = i10;
        this.f48053c = str2;
        this.f48057g = callable;
        this.f48058h = str3;
        this.f48054d = str4;
        this.f48052b = num;
        this.f48059i = callable2;
    }

    public final int a() {
        Callable callable = this.f48057g;
        if (callable == null) {
            return this.f48056f;
        }
        try {
            return ((Integer) callable.call()).intValue();
        } catch (Throwable unused) {
            return -1;
        }
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        String str = this.f48051a;
        if (str != null) {
            objectWriter.q("content_type").u(str);
        }
        String str2 = this.f48053c;
        if (str2 != null) {
            objectWriter.q("filename").u(str2);
        }
        objectWriter.q("type").I(iLogger, this.f48055e);
        String str3 = this.f48058h;
        if (str3 != null) {
            objectWriter.q("attachment_type").u(str3);
        }
        String str4 = this.f48054d;
        if (str4 != null) {
            objectWriter.q(SentryBaseEvent.JsonKeys.PLATFORM).u(str4);
        }
        Integer num = this.f48052b;
        if (num != null) {
            objectWriter.q("item_count").C(num);
        }
        objectWriter.q("length").e(a());
        Integer num2 = null;
        Callable callable = this.f48059i;
        if (callable != null) {
            try {
                num2 = (Integer) callable.call();
            } catch (Throwable unused) {
            }
        }
        if (num2 != null) {
            objectWriter.q("meta_length").C(num2);
        }
        HashMap hashMap = this.f48060j;
        if (hashMap != null) {
            for (String str5 : hashMap.keySet()) {
                Object obj = this.f48060j.get(str5);
                objectWriter.q(str5);
                objectWriter.I(iLogger, obj);
            }
        }
        objectWriter.F();
    }

    public W0(EnumC3853e1 enumC3853e1, Callable callable, String str, String str2, String str3, String str4, Integer num) {
        this(enumC3853e1, -1, callable, str, str2, str3, str4, num, null);
    }

    public W0(EnumC3853e1 enumC3853e1, Callable callable, String str, String str2, String str3) {
        this(enumC3853e1, callable, str, str2, str3, null, null);
    }
}
