package de;

import android.content.res.AssetManager;
import be.C1207b;
import java.io.File;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: de.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C3744m {

    /* JADX INFO: renamed from: a */
    public final C1207b f15858a;

    /* JADX INFO: renamed from: b */
    public XmlPullParser f15859b;

    public C3744m(C1207b c1207b) {
        this.f15858a = c1207b;
    }

    /* JADX INFO: renamed from: a */
    public final long m19344a() throws XmlPullParserException, IOException {
        int next;
        if (this.f15859b == null) {
            throw new XmlPullParserException("Manifest file needs to be loaded before parsing.");
        }
        do {
            next = this.f15859b.next();
            if (next == 2) {
                if (!this.f15859b.getName().equals("manifest")) {
                    break;
                }
                String attributeValue = this.f15859b.getAttributeValue("http://schemas.android.com/apk/res/android", "versionCode");
                String attributeValue2 = this.f15859b.getAttributeValue("http://schemas.android.com/apk/res/android", "versionCodeMajor");
                if (attributeValue == null) {
                    throw new XmlPullParserException("Manifest entry doesn't contain 'versionCode' attribute.");
                }
                try {
                    int i10 = Integer.parseInt(attributeValue);
                    if (attributeValue2 == null) {
                        return i10;
                    }
                    try {
                        return (((long) Integer.parseInt(attributeValue2)) << 32) | (((long) i10) & 4294967295L);
                    } catch (NumberFormatException e10) {
                        throw new XmlPullParserException(String.format("Couldn't parse versionCodeMajor to int: %s", e10.getMessage()));
                    }
                } catch (NumberFormatException e11) {
                    throw new XmlPullParserException(String.format("Couldn't parse versionCode to int: %s", e11.getMessage()));
                }
            }
        } while (next != 1);
        throw new XmlPullParserException("Couldn't find manifest entry at top-level.");
    }

    /* JADX INFO: renamed from: b */
    public final void m19345b(AssetManager assetManager, File file) {
        this.f15859b = assetManager.openXmlResourceParser(C1207b.m6625c(assetManager, file), "AndroidManifest.xml");
    }
}
