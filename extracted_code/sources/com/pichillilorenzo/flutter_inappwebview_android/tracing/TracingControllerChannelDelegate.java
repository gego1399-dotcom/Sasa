package com.pichillilorenzo.flutter_inappwebview_android.tracing;

import C4.d;
import C4.m;
import com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.Map;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public class TracingControllerChannelDelegate extends ChannelDelegateImpl {
    private TracingControllerManager tracingControllerManager;

    public TracingControllerChannelDelegate(TracingControllerManager tracingControllerManager, MethodChannel methodChannel) {
        super(methodChannel);
        this.tracingControllerManager = tracingControllerManager;
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl, com.pichillilorenzo.flutter_inappwebview_android.types.Disposable
    public void dispose() {
        super.dispose();
        this.tracingControllerManager = null;
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl, com.pichillilorenzo.flutter_inappwebview_android.types.IChannelDelegate, io.flutter.plugin.common.d
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        m mVar;
        FileOutputStream fileOutputStream;
        TracingControllerManager.init();
        mVar = TracingControllerManager.tracingController;
        String str = methodCall.f47337a;
        str.getClass();
        switch (str) {
            case "isTracing":
                if (mVar == null) {
                    result.success(Boolean.FALSE);
                    break;
                } else {
                    result.success(Boolean.valueOf(mVar.b()));
                    break;
                }
            case "stop":
                if (mVar != null && d.b("TRACING_CONTROLLER_BASIC_USAGE")) {
                    String str2 = (String) methodCall.a("filePath");
                    if (str2 != null) {
                        try {
                            fileOutputStream = new FileOutputStream(str2);
                        } catch (FileNotFoundException e10) {
                            e10.printStackTrace();
                            result.success(Boolean.FALSE);
                            return;
                        }
                    } else {
                        fileOutputStream = null;
                    }
                    result.success(Boolean.valueOf(mVar.d(fileOutputStream, Executors.newSingleThreadExecutor())));
                    break;
                } else {
                    result.success(Boolean.FALSE);
                    break;
                }
                break;
            case "start":
                if (mVar != null && d.b("TRACING_CONTROLLER_BASIC_USAGE")) {
                    Map<String, Object> map = (Map) methodCall.a("settings");
                    TracingSettings tracingSettings = new TracingSettings();
                    tracingSettings.parse2(map);
                    mVar.c(TracingControllerManager.buildTracingConfig(tracingSettings));
                    result.success(Boolean.TRUE);
                    break;
                } else {
                    result.success(Boolean.FALSE);
                    break;
                }
            default:
                result.notImplemented();
                break;
        }
    }
}
