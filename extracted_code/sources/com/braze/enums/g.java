package com.braze.enums;

import P4.y;
import com.braze.models.IPutIntoJson;
import kotlin.NoWhenBranchMatchedException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class g implements IPutIntoJson {

    /* renamed from: a, reason: collision with root package name */
    public static final g f24456a;

    /* renamed from: b, reason: collision with root package name */
    public static final g f24457b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ g[] f24458c;

    static {
        g gVar = new g("SUBSCRIBED", 0);
        f24456a = gVar;
        g gVar2 = new g("UNSUBSCRIBED", 1);
        f24457b = gVar2;
        g[] gVarArr = {gVar, gVar2};
        f24458c = gVarArr;
        y.P(gVarArr);
    }

    public g(String str, int i10) {
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f24458c.clone();
    }

    @Override // com.braze.models.IPutIntoJson
    /* renamed from: forJsonPut */
    public final Object getKey() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "subscribed";
        }
        if (ordinal == 1) {
            return "unsubscribed";
        }
        throw new NoWhenBranchMatchedException();
    }
}
