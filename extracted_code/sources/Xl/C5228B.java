package xl;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import wl.P;
import wl.y0;

/* renamed from: xl.B, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5228B implements SerialDescriptor {

    /* renamed from: b, reason: collision with root package name */
    public static final C5228B f57772b = new C5228B();

    /* renamed from: c, reason: collision with root package name */
    public static final String f57773c = "kotlinx.serialization.json.JsonObject";

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ P f57774a;

    public C5228B() {
        y0 y0Var = y0.f57262a;
        p pVar = p.f57814a;
        SerialDescriptor keyDesc = y0Var.getDescriptor();
        SerialDescriptor valueDesc = pVar.getDescriptor();
        Intrinsics.d(keyDesc, "keyDesc");
        Intrinsics.d(valueDesc, "valueDesc");
        this.f57774a = new P("kotlin.collections.LinkedHashMap", keyDesc, valueDesc);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean b() {
        this.f57774a.getClass();
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int c(String name) {
        Intrinsics.d(name, "name");
        return this.f57774a.c(name);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int d() {
        this.f57774a.getClass();
        return 2;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String e(int i10) {
        this.f57774a.getClass();
        return String.valueOf(i10);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List f(int i10) {
        return this.f57774a.f(i10);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor g(int i10) {
        return this.f57774a.g(i10);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List getAnnotations() {
        this.f57774a.getClass();
        return CollectionsKt.emptyList();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String h() {
        return f57773c;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean i(int i10) {
        this.f57774a.i(i10);
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean isInline() {
        this.f57774a.getClass();
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final P4.y l() {
        this.f57774a.getClass();
        return ul.k.m;
    }
}
