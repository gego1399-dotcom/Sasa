package io.sentry.android.replay;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Regex;

/* renamed from: io.sentry.android.replay.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3836a extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public static final C3836a f48752c = new C3836a(0);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new Regex("_[a-z]");
    }
}
