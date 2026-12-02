package wf;

/* JADX INFO: renamed from: wf.d */
/* JADX INFO: loaded from: classes2.dex */
public @interface InterfaceC12576d {

    /* JADX INFO: renamed from: wf.d$a */
    public enum a {
        DEFAULT,
        SIGNED,
        FIXED
    }

    a intEncoding() default a.DEFAULT;

    int tag();
}
