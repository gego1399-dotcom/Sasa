package io.flutter.plugins.firebase.core;

import Id.b;
import androidx.room.I;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class FlutterFirebaseCoreRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<b> getComponents() {
        return Collections.singletonList(I.Z("flutter-fire-core", "4.7.0"));
    }
}
