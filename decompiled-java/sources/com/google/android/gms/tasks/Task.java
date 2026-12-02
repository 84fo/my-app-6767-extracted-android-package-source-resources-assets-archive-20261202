package com.google.android.gms.tasks;

import android.app.Activity;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import p457tb.InterfaceC11276c;
import p457tb.InterfaceC11280e;
import p457tb.InterfaceC11282f;
import p457tb.InterfaceC11284g;
import p457tb.InterfaceC11290j;

/* JADX INFO: loaded from: classes.dex */
public abstract class Task<TResult> {
    @NonNull
    /* JADX INFO: renamed from: a */
    public Task<TResult> mo12257a(@NonNull Executor executor, @NonNull InterfaceC11280e interfaceC11280e) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented");
    }

    @NonNull
    public Task<TResult> addOnCompleteListener(@NonNull OnCompleteListener<TResult> onCompleteListener) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public Task<TResult> mo12258b(@NonNull Activity activity, @NonNull OnCompleteListener<TResult> onCompleteListener) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public Task<TResult> mo12259c(@NonNull Executor executor, @NonNull OnCompleteListener<TResult> onCompleteListener) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public abstract Task<TResult> mo12260d(@NonNull Executor executor, @NonNull InterfaceC11282f interfaceC11282f);

    @NonNull
    /* JADX INFO: renamed from: e */
    public abstract Task<TResult> mo12261e(@NonNull InterfaceC11282f interfaceC11282f);

    @NonNull
    /* JADX INFO: renamed from: f */
    public abstract Task<TResult> mo12262f(@NonNull Executor executor, @NonNull InterfaceC11284g<? super TResult> interfaceC11284g);

    @NonNull
    /* JADX INFO: renamed from: g */
    public abstract Task<TResult> mo12263g(@NonNull InterfaceC11284g<? super TResult> interfaceC11284g);

    public abstract Exception getException();

    public abstract TResult getResult();

    @NonNull
    /* JADX INFO: renamed from: h */
    public <TContinuationResult> Task<TContinuationResult> mo12264h(@NonNull Executor executor, @NonNull InterfaceC11276c<TResult, TContinuationResult> interfaceC11276c) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public <TContinuationResult> Task<TContinuationResult> mo12265i(@NonNull Executor executor, @NonNull InterfaceC11276c<TResult, Task<TContinuationResult>> interfaceC11276c) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    public abstract boolean isSuccessful();

    @NonNull
    /* JADX INFO: renamed from: j */
    public <TContinuationResult> Task<TContinuationResult> mo12266j(@NonNull InterfaceC11276c<TResult, Task<TContinuationResult>> interfaceC11276c) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    /* JADX INFO: renamed from: k */
    public abstract <X extends Throwable> TResult mo12267k(@NonNull Class<X> cls);

    /* JADX INFO: renamed from: l */
    public abstract boolean mo12268l();

    /* JADX INFO: renamed from: m */
    public abstract boolean mo12269m();

    @NonNull
    /* JADX INFO: renamed from: n */
    public <TContinuationResult> Task<TContinuationResult> mo12270n(@NonNull Executor executor, @NonNull InterfaceC11290j<TResult, TContinuationResult> interfaceC11290j) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }

    @NonNull
    /* JADX INFO: renamed from: o */
    public <TContinuationResult> Task<TContinuationResult> mo12271o(@NonNull InterfaceC11290j<TResult, TContinuationResult> interfaceC11290j) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }
}
