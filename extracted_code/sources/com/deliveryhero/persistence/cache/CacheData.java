package com.deliveryhero.persistence.cache;

import Ne.c;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import sl.g;
import vl.InterfaceC5073b;
import wl.AbstractC5155i0;
import wl.C5159k0;
import wl.t0;
import xl.w;
import za.f;

@g
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 '*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002('B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B1\b\u0017\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJB\u0010\u0019\u001a\u00020\u0018\"\u0004\b\u0001\u0010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u0016HÇ\u0001¢\u0006\u0004\b\u0019\u0010\u001aR \u0010\u0003\u001a\u00028\u00008\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u001b\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR(\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010 \u0012\u0004\b%\u0010\u001f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0011\u0010&\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b&\u0010\u000f¨\u0006)"}, d2 = {"Lcom/deliveryhero/persistence/cache/CacheData;", "T", "", "data", "", "expiryDateInSeconds", "<init>", "(Ljava/lang/Object;J)V", "", "seen1", "Lwl/t0;", "serializationConstructorMarker", "(ILjava/lang/Object;JLwl/t0;)V", "", "isExpiryDateAlreadyConvertedToTimestamp", "()Z", "T0", "self", "Lvl/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "Lkotlinx/serialization/KSerializer;", "typeSerial0", "", "write$Self", "(Lcom/deliveryhero/persistence/cache/CacheData;Lvl/b;Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/KSerializer;)V", "Ljava/lang/Object;", "getData", "()Ljava/lang/Object;", "getData$annotations", "()V", "J", "getExpiryDateInSeconds", "()J", "setExpiryDateInSeconds", "(J)V", "getExpiryDateInSeconds$annotations", "isExpired", "Companion", "$serializer", "pandora-persistence_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes.dex */
public final class CacheData<T> {
    private static final SerialDescriptor $cachedDescriptor;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final long NEVER_EXPIRING = 0;
    public static final int ONE_YEAR_IN_SECONDS = 31536000;

    @c(alternate = {"a"}, value = "data")
    private final T data;

    @c(alternate = {"b"}, value = "expiryDateInSeconds")
    private long expiryDateInSeconds;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J)\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\t0\b\"\u0004\b\u0001\u0010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\bHÆ\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/deliveryhero/persistence/cache/CacheData$Companion;", "", "()V", "NEVER_EXPIRING", "", "ONE_YEAR_IN_SECONDS", "", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/deliveryhero/persistence/cache/CacheData;", "T0", "typeSerial0", "pandora-persistence_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final <T0> KSerializer serializer(KSerializer typeSerial0) {
            Intrinsics.d(typeSerial0, "typeSerial0");
            return new CacheData$$serializer(typeSerial0);
        }

        private Companion() {
        }
    }

    static {
        C5159k0 c5159k0 = new C5159k0("com.deliveryhero.persistence.cache.CacheData", null, 2);
        c5159k0.j("data", false);
        c5159k0.j("expiryDateInSeconds", false);
        $cachedDescriptor = c5159k0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @kotlin.c
    public /* synthetic */ CacheData(int i10, @w(names = {"data", "a"}) Object obj, @w(names = {"expiryDateInSeconds", "b"}) long j10, t0 t0Var) {
        if (3 != (i10 & 3)) {
            AbstractC5155i0.j(i10, 3, $cachedDescriptor);
            throw null;
        }
        this.data = obj;
        this.expiryDateInSeconds = j10;
        if (j10 == 0 || isExpiryDateAlreadyConvertedToTimestamp()) {
            return;
        }
        this.expiryDateInSeconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()) + this.expiryDateInSeconds;
    }

    @w(names = {"data", "a"})
    public static /* synthetic */ void getData$annotations() {
    }

    @w(names = {"expiryDateInSeconds", "b"})
    public static /* synthetic */ void getExpiryDateInSeconds$annotations() {
    }

    private final boolean isExpiryDateAlreadyConvertedToTimestamp() {
        return this.expiryDateInSeconds > 31536000;
    }

    public static final <T0> void write$Self(CacheData<T0> self, InterfaceC5073b output, SerialDescriptor serialDesc, KSerializer typeSerial0) {
        Intrinsics.d(self, "self");
        Intrinsics.d(output, "output");
        Intrinsics.d(serialDesc, "serialDesc");
        Intrinsics.d(typeSerial0, "typeSerial0");
        f fVar = (f) output;
        fVar.K(serialDesc, 0, typeSerial0, ((CacheData) self).data);
        fVar.J(serialDesc, 1, ((CacheData) self).expiryDateInSeconds);
    }

    public final T getData() {
        return this.data;
    }

    public final long getExpiryDateInSeconds() {
        return this.expiryDateInSeconds;
    }

    public final boolean isExpired() {
        long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        long j10 = this.expiryDateInSeconds;
        return 1 <= j10 && j10 < seconds;
    }

    public final void setExpiryDateInSeconds(long j10) {
        this.expiryDateInSeconds = j10;
    }

    public CacheData(T t9, long j10) {
        this.data = t9;
        this.expiryDateInSeconds = j10;
        if (j10 == 0 || isExpiryDateAlreadyConvertedToTimestamp()) {
            return;
        }
        this.expiryDateInSeconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()) + this.expiryDateInSeconds;
    }
}
