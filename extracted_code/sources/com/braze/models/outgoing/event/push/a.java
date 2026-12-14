package com.braze.models.outgoing.event.push;

import com.braze.enums.d;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class a extends com.braze.models.outgoing.event.b {

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f24857j = 0;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f24858i;

    public a(JSONObject jSONObject, String str) {
        super(d.f24432i, jSONObject, 0.0d, 12);
        this.f24858i = Intrinsics.areEqual(str, "ab_none");
    }
}
