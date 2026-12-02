package me;

import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;
import je.C6866n;

/* JADX INFO: renamed from: me.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C8054j implements FilenameFilter {

    /* JADX INFO: renamed from: a */
    public final Pattern f30212a;

    public C8054j(Pattern pattern) {
        this.f30212a = (Pattern) C6866n.m28866l(pattern);
    }

    @Override // java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return this.f30212a.matcher(str).matches();
    }
}
