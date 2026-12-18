SUMMARY = "Qualcomm UEFI secure on-device daemon (uefi_sec) - MinkCom variant"
DESCRIPTION = "uefi_mink_sec: on-device systemd daemon that periodically syncs the UEFI \
secure-variable tables to the UEFISecApp trustlet. This recipe builds the \
MinkCom-based 'uefi_sec_mink' variant from cbsp-boot-utilities"
HOMEPAGE = "https://github.com/qualcomm/cbsp-boot-utilities"

LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

# PR #67 "uefi_sec_mink: add MinkCom-based UEFI security utility" is still OPEN and
# lives on the contributor fork quicthogaru/cbsp-boot-utilities (branch main).
# We pin SRCREV to the PR head commit.

SRCREV = "7e3990d36f8215115c76fe8d18556530d4e1ae1f"

S = "${UNPACKDIR}/${BP}/uefi_sec_mink"

inherit autotools pkgconfig systemd

# glib-2.0                 - required by configure.ac (PKG_CHECK_MODULES GLIB)
# minkipc                  - provides minkadaptor.pc, <MinkCom.h> and -lminkadaptor
# mink-idl-compiler-native - provides the host 'idlc' used to generate the
#                            IClientEnv/IIO/ICredentials/IUEFISecApp headers
DEPENDS += " \
    glib-2.0 \
    minkipc \
    mink-idl-compiler-native \
"

# Resolve the systemd unit dir explicitly instead of letting configure probe
# pkg-config (which can return a host path under cross-compilation).
EXTRA_OECONF += "--with-systemdunitdir=${systemd_system_unitdir}"

SYSTEMD_SERVICE:${PN} = "uefi_sec_mink.service"

# uefi_sec_mink.service: Requires=qteesupplicant.service, provided by minkipc.
RDEPENDS:${PN} += "minkipc-qteesupplicant"
