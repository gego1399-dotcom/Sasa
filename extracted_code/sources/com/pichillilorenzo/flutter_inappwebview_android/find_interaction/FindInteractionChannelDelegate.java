package com.pichillilorenzo.flutter_inappwebview_android.find_interaction;

import A.B;
import com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl;
import com.pichillilorenzo.flutter_inappwebview_android.types.FindSession;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class FindInteractionChannelDelegate extends ChannelDelegateImpl {
    private FindInteractionController findInteractionController;

    public FindInteractionChannelDelegate(FindInteractionController findInteractionController, MethodChannel methodChannel) {
        super(methodChannel);
        this.findInteractionController = findInteractionController;
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl, com.pichillilorenzo.flutter_inappwebview_android.types.Disposable
    public void dispose() {
        super.dispose();
        this.findInteractionController = null;
    }

    public void onFindResultReceived(int i10, int i11, boolean z5) {
        FindInteractionController findInteractionController;
        MethodChannel channel = getChannel();
        if (channel == null) {
            return;
        }
        if (z5 && (findInteractionController = this.findInteractionController) != null && findInteractionController.webView != null) {
            findInteractionController.activeFindSession = new FindSession(i11, i10);
        }
        HashMap hashMap = new HashMap();
        B.t(i10, hashMap, "activeMatchOrdinal", i11, "numberOfMatches");
        hashMap.put("isDoneCounting", Boolean.valueOf(z5));
        channel.a("onFindResultReceived", hashMap, null);
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl, com.pichillilorenzo.flutter_inappwebview_android.types.IChannelDelegate, io.flutter.plugin.common.d
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        FindSession findSession;
        String str = methodCall.f47337a;
        str.getClass();
        switch (str) {
            case "getSearchText":
                FindInteractionController findInteractionController = this.findInteractionController;
                if (findInteractionController == null) {
                    result.success(Boolean.FALSE);
                    break;
                } else {
                    result.success(findInteractionController.searchText);
                    break;
                }
            case "findAll":
                if (this.findInteractionController != null) {
                    this.findInteractionController.findAll((String) methodCall.a("find"));
                }
                result.success(Boolean.TRUE);
                break;
            case "findNext":
                if (this.findInteractionController != null) {
                    this.findInteractionController.findNext(((Boolean) methodCall.a("forward")).booleanValue());
                }
                result.success(Boolean.TRUE);
                break;
            case "setSearchText":
                FindInteractionController findInteractionController2 = this.findInteractionController;
                if (findInteractionController2 == null) {
                    result.success(Boolean.FALSE);
                    break;
                } else {
                    findInteractionController2.searchText = (String) methodCall.a("searchText");
                    result.success(Boolean.TRUE);
                    break;
                }
            case "clearMatches":
                FindInteractionController findInteractionController3 = this.findInteractionController;
                if (findInteractionController3 != null) {
                    findInteractionController3.clearMatches();
                }
                result.success(Boolean.TRUE);
                break;
            case "getActiveFindSession":
                FindInteractionController findInteractionController4 = this.findInteractionController;
                if (findInteractionController4 != null && (findSession = findInteractionController4.activeFindSession) != null) {
                    result.success(findSession.toMap());
                    break;
                } else {
                    result.success(null);
                    break;
                }
                break;
            default:
                result.notImplemented();
                break;
        }
    }
}
