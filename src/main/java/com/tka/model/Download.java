package com.tka.model;

import java.util.Objects;

public class Download {

    private String sr;
    private String name;
    private String version;
    private boolean bit32Available;
    private boolean bit64Available;
    private boolean commonAvailable;

    public Download(String sr,
                    String name,
                    String version,
                    boolean bit32Available,
                    boolean bit64Available,
                    boolean commonAvailable) {

        this.sr = sr;
        this.name = name;
        this.version = version;
        this.bit32Available = bit32Available;
        this.bit64Available = bit64Available;
        this.commonAvailable = commonAvailable;
    }

    public String getSr() {
        return sr;
    }

    public String getName() {
        return name;
    }

    public String getVersion() {
        return version;
    }

    public boolean isBit32Available() {
        return bit32Available;
    }

    public boolean isBit64Available() {
        return bit64Available;
    }

    public boolean isCommonAvailable() {
        return commonAvailable;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Download)) return false;

        Download that = (Download) o;

        return bit32Available == that.bit32Available
                && bit64Available == that.bit64Available
                && commonAvailable == that.commonAvailable
                && Objects.equals(sr, that.sr)
                && Objects.equals(name, that.name)
                && Objects.equals(version, that.version);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                sr,
                name,
                version,
                bit32Available,
                bit64Available,
                commonAvailable);
    }

    @Override
    public String toString() {
        return "Download{" +
                "sr='" + sr + '\'' +
                ", name='" + name + '\'' +
                ", version='" + version + '\'' +
                ", bit32Available=" + bit32Available +
                ", bit64Available=" + bit64Available +
                ", commonAvailable=" + commonAvailable +
                '}';
    }
}