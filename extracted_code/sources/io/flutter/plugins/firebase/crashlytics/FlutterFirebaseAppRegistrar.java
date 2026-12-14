package io.flutter.plugins.firebase.crashlytics;

import Id.b;
import androidx.room.I;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class FlutterFirebaseAppRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<b> getComponents() {
        return Collections.singletonList(I.Z("flutter-fire-cls", "5.2.0"));
    }
}
