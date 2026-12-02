package com.withpersona.sdk2.inquiry.network.dto;

import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: loaded from: classes3.dex */
public final class NetworkInquiryModule_Companion_UserAgentFactory implements InterfaceC12697d<String> {

    public static final class InstanceHolder {
        static final NetworkInquiryModule_Companion_UserAgentFactory INSTANCE = new NetworkInquiryModule_Companion_UserAgentFactory();

        private InstanceHolder() {
        }
    }

    public static NetworkInquiryModule_Companion_UserAgentFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static String userAgent() {
        return (String) C12701h.m48415e(NetworkInquiryModule.INSTANCE.userAgent());
    }

    @Override // yt.InterfaceC13406a
    public String get() {
        return userAgent();
    }
}
