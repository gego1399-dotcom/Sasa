package io.sentry.android.replay;

import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.MatchResult;
import kotlin.text.StringsKt;

/* renamed from: io.sentry.android.replay.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3839d extends Lambda implements Function1 {

    /* renamed from: d, reason: collision with root package name */
    public static final C3839d f48818d;

    /* renamed from: e, reason: collision with root package name */
    public static final C3839d f48819e;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f48820c;

    static {
        int i10 = 1;
        f48818d = new C3839d(i10, 0);
        f48819e = new C3839d(i10, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3839d(int i10, int i11) {
        super(i10);
        this.f48820c = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f48820c) {
            case 0:
                MatchResult it = (MatchResult) obj;
                Intrinsics.d(it, "it");
                String upperCase = String.valueOf(StringsKt.H1(it.getValue())).toUpperCase(Locale.ROOT);
                Intrinsics.c(upperCase, "toUpperCase(...)");
                return upperCase;
            default:
                Map.Entry entry = (Map.Entry) obj;
                Intrinsics.d(entry, "<name for destructuring parameter 0>");
                return ((String) entry.getKey()) + '=' + ((String) entry.getValue());
        }
    }
}
