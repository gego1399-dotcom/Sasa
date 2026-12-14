package Em;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: Em.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0300e extends C0298c {
    @Override // Em.C0298c
    public final List a(Executor executor) {
        return Arrays.asList(new C0308m(), new C0312q(executor));
    }

    @Override // Em.C0298c
    public final List b() {
        return Collections.singletonList(new C0299d(1));
    }
}
