package com.incognia.internal;

import android.location.Location;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class lI {

    /* renamed from: b, reason: collision with root package name */
    public final S0A f37611b;

    public lI(fJi fji, S0A s0a) {
        this.f37611b = s0a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final a1 b(Location location) {
        Object m66constructorimpl;
        String str;
        Integer num;
        if (location == null) {
            return null;
        }
        if (((JSONObject) this.f37611b.f36368b.get()).optBoolean((String) wGk.q1O.getValue(), true)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                m66constructorimpl = Result.m66constructorimpl(location.toString());
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m72isFailureimpl(m66constructorimpl)) {
                m66constructorimpl = null;
            }
            str = (String) m66constructorimpl;
        } else {
            str = null;
        }
        if (((JSONObject) this.f37611b.f36368b.get()).optBoolean((String) wGk.oMV.getValue(), true)) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                num = Result.m66constructorimpl(fJi.b(location));
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.INSTANCE;
                num = Result.m66constructorimpl(ResultKt.createFailure(th3));
            }
            r0 = Result.m72isFailureimpl(num) ? null : num;
        }
        return new a1(str, r0);
    }
}
