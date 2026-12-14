package gi;

import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.io.OutputStream;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import za.C5409a;

/* renamed from: gi.F, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3383F extends ObjectInputStream implements InputStreamRetargetInterface {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45384a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3383F(int i10, InputStream inputStream) {
        super(inputStream);
        this.f45384a = i10;
    }

    private /* synthetic */ long a(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    private /* synthetic */ long b(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.ObjectInputStream
    public ObjectStreamClass readClassDescriptor() {
        switch (this.f45384a) {
            case 1:
                ObjectStreamClass resultClassDescriptor = super.readClassDescriptor();
                if (Intrinsics.areEqual(resultClassDescriptor.getName(), "com.facebook.appevents.AppEventsLogger$AccessTokenAppIdPair$SerializationProxyV1")) {
                    resultClassDescriptor = ObjectStreamClass.lookup(C5409a.class);
                } else if (Intrinsics.areEqual(resultClassDescriptor.getName(), "com.facebook.appevents.AppEventsLogger$AppEvent$SerializationProxyV2")) {
                    resultClassDescriptor = ObjectStreamClass.lookup(za.d.class);
                }
                Intrinsics.c(resultClassDescriptor, "resultClassDescriptor");
                return resultClassDescriptor;
            default:
                return super.readClassDescriptor();
        }
    }

    @Override // java.io.ObjectInputStream
    public Class resolveClass(ObjectStreamClass objectStreamClass) {
        switch (this.f45384a) {
            case 0:
                Set o02 = ArraysKt.o0(new String[]{"java.util.Arrays$ArrayList", "java.util.ArrayList", "java.lang.String", "[Ljava.lang.String;"});
                String name = objectStreamClass != null ? objectStreamClass.getName() : null;
                if (name == null || o02.contains(name)) {
                    return super.resolveClass(objectStreamClass);
                }
                throw new ClassNotFoundException(objectStreamClass.getName());
            default:
                return super.resolveClass(objectStreamClass);
        }
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        switch (this.f45384a) {
            case 0:
                return a(outputStream);
            default:
                return b(outputStream);
        }
    }
}
