package com.checkout.components.interfaces.model;

import Dj.a;
import P4.y;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/checkout/components/interfaces/model/StoredCardDisplayMode;", "", "DEFAULT_ONLY", "ALL", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class StoredCardDisplayMode {
    public static final StoredCardDisplayMode ALL;
    public static final StoredCardDisplayMode DEFAULT_ONLY;

    /* renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ StoredCardDisplayMode[] f26080a;

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ a f26081b;

    static {
        StoredCardDisplayMode storedCardDisplayMode = new StoredCardDisplayMode("DEFAULT_ONLY", 0);
        DEFAULT_ONLY = storedCardDisplayMode;
        StoredCardDisplayMode storedCardDisplayMode2 = new StoredCardDisplayMode("ALL", 1);
        ALL = storedCardDisplayMode2;
        StoredCardDisplayMode[] storedCardDisplayModeArr = {storedCardDisplayMode, storedCardDisplayMode2};
        f26080a = storedCardDisplayModeArr;
        f26081b = y.P(storedCardDisplayModeArr);
    }

    private StoredCardDisplayMode(String str, int i10) {
    }

    public static a getEntries() {
        return f26081b;
    }

    public static StoredCardDisplayMode valueOf(String str) {
        return (StoredCardDisplayMode) Enum.valueOf(StoredCardDisplayMode.class, str);
    }

    public static StoredCardDisplayMode[] values() {
        return (StoredCardDisplayMode[]) f26080a.clone();
    }
}
