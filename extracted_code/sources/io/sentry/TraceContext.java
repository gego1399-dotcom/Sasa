package io.sentry;

import com.shakebugs.shake.chat.ChatNotification;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryEvent;
import io.sentry.SentryReplayEvent;
import io.sentry.protocol.SentryId;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class TraceContext implements P {

    /* renamed from: a, reason: collision with root package name */
    public final SentryId f48000a;

    /* renamed from: b, reason: collision with root package name */
    public final String f48001b;

    /* renamed from: c, reason: collision with root package name */
    public final String f48002c;

    /* renamed from: d, reason: collision with root package name */
    public final String f48003d;

    /* renamed from: e, reason: collision with root package name */
    public final String f48004e;

    /* renamed from: f, reason: collision with root package name */
    public final String f48005f;

    /* renamed from: g, reason: collision with root package name */
    public final String f48006g;

    /* renamed from: h, reason: collision with root package name */
    public final String f48007h;

    /* renamed from: i, reason: collision with root package name */
    public final String f48008i;

    /* renamed from: j, reason: collision with root package name */
    public final SentryId f48009j;

    /* renamed from: k, reason: collision with root package name */
    public ConcurrentHashMap f48010k;

    public TraceContext(SentryId sentryId, String str, String str2, String str3, String str4, String str5, String str6, String str7, SentryId sentryId2, String str8) {
        this.f48000a = sentryId;
        this.f48001b = str;
        this.f48002c = str2;
        this.f48003d = str3;
        this.f48004e = str4;
        this.f48005f = str5;
        this.f48006g = str6;
        this.f48008i = str7;
        this.f48009j = sentryId2;
        this.f48007h = str8;
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        objectWriter.q("trace_id").I(iLogger, this.f48000a);
        objectWriter.q("public_key").u(this.f48001b);
        String str = this.f48002c;
        if (str != null) {
            objectWriter.q("release").u(str);
        }
        String str2 = this.f48003d;
        if (str2 != null) {
            objectWriter.q(SentryBaseEvent.JsonKeys.ENVIRONMENT).u(str2);
        }
        String str3 = this.f48004e;
        if (str3 != null) {
            objectWriter.q(ChatNotification.USER).u(str3);
        }
        String str4 = this.f48005f;
        if (str4 != null) {
            objectWriter.q(SentryEvent.JsonKeys.TRANSACTION).u(str4);
        }
        String str5 = this.f48006g;
        if (str5 != null) {
            objectWriter.q("sample_rate").u(str5);
        }
        String str6 = this.f48007h;
        if (str6 != null) {
            objectWriter.q("sample_rand").u(str6);
        }
        String str7 = this.f48008i;
        if (str7 != null) {
            objectWriter.q("sampled").u(str7);
        }
        SentryId sentryId = this.f48009j;
        if (sentryId != null) {
            objectWriter.q(SentryReplayEvent.JsonKeys.REPLAY_ID).I(iLogger, sentryId);
        }
        ConcurrentHashMap concurrentHashMap = this.f48010k;
        if (concurrentHashMap != null) {
            for (String str8 : concurrentHashMap.keySet()) {
                Rh.C.z(this.f48010k, str8, objectWriter, str8, iLogger);
            }
        }
        objectWriter.F();
    }
}
