package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.github.luben.zstd.BuildConfig;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import p220jg.C6877c;
import p220jg.C6879e;
import p220jg.C6882h;
import p335of.C9643c;
import p591yf.C13249f;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m14735a(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName != null ? m14739e(installerPackageName) : BuildConfig.FLAVOR;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ String m14736b(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.minSdkVersion) : BuildConfig.FLAVOR;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ String m14737c(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : BuildConfig.FLAVOR;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ String m14738d(Context context) {
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
            return "tv";
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            return "watch";
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return "auto";
        }
        return context.getPackageManager().hasSystemFeature("android.hardware.type.embedded") ? "embedded" : BuildConfig.FLAVOR;
    }

    /* JADX INFO: renamed from: e */
    public static String m14739e(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C9643c<?>> getComponents() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C6877c.m28924c());
        arrayList.add(C13249f.m50664g());
        arrayList.add(C6882h.m28932b("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(C6882h.m28932b("fire-core", "22.0.1"));
        arrayList.add(C6882h.m28932b("device-name", m14739e(Build.PRODUCT)));
        arrayList.add(C6882h.m28932b("device-model", m14739e(Build.DEVICE)));
        arrayList.add(C6882h.m28932b("device-brand", m14739e(Build.BRAND)));
        arrayList.add(C6882h.m28933c("android-target-sdk", new C6882h.a() { // from class: hf.f
            @Override // p220jg.C6882h.a
            /* JADX INFO: renamed from: a */
            public final String mo26837a(Object obj) {
                return FirebaseCommonRegistrar.m14737c((Context) obj);
            }
        }));
        arrayList.add(C6882h.m28933c("android-min-sdk", new C6882h.a() { // from class: hf.g
            @Override // p220jg.C6882h.a
            /* JADX INFO: renamed from: a */
            public final String mo26837a(Object obj) {
                return FirebaseCommonRegistrar.m14736b((Context) obj);
            }
        }));
        arrayList.add(C6882h.m28933c("android-platform", new C6882h.a() { // from class: hf.h
            @Override // p220jg.C6882h.a
            /* JADX INFO: renamed from: a */
            public final String mo26837a(Object obj) {
                return FirebaseCommonRegistrar.m14738d((Context) obj);
            }
        }));
        arrayList.add(C6882h.m28933c("android-installer", new C6882h.a() { // from class: hf.i
            @Override // p220jg.C6882h.a
            /* JADX INFO: renamed from: a */
            public final String mo26837a(Object obj) {
                return FirebaseCommonRegistrar.m14735a((Context) obj);
            }
        }));
        String strM28929a = C6879e.m28929a();
        if (strM28929a != null) {
            arrayList.add(C6882h.m28932b("kotlin", strM28929a));
        }
        return arrayList;
    }
}
