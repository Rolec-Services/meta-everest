SUMMARY = "Rapid YAML"
AUTHOR = "Joao Paulo Magalhaes"
HOMEPAGE = "https://github.com/biojppm/rapidyaml.git"
SECTION = "libs"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=11a6f80850f6993383976130ad87005e"

SRC_URI = "gitsm://github.com/biojppm/rapidyaml.git;branch=master;protocol=https"

inherit cmake

#S = "${WORKDIR}/git"
PE = "1"
PV = "0.11.1"

SRCREV = "119b6042064d3828819e428e32e5a0f3035d5643"

EXTRA_OECMAKE += "-DBUILD_SHARED_LIBS=ON"
