cmake_minimum_required(VERSION 3.22.1)

project("demonativecr")

add_library(${CMAKE_PROJECT_NAME} SHARED
        native-lib.cpp
        Calculator.cpp
)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

# Find required libraries
find_library(log-lib log)

# Link C++ standard library statically with ABI support
target_link_libraries(
        ${CMAKE_PROJECT_NAME}
        android
        log
        c++_static
        c++abi
)