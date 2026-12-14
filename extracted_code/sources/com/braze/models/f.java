package com.braze.models;

import java.util.Objects;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;

/* loaded from: classes.dex */
public final class f implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONArray f24831a;

    public f(JSONArray jSONArray) {
        this.f24831a = jSONArray;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(Objects.nonNull(this.f24831a.opt(((Number) obj).intValue())));
    }
}
