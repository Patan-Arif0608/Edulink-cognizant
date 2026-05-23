import React, { useContext } from "react";
import identityApi from "../../api/identityApi";
import SectionHeader from "../../components/shared/SectionHeader";
import CreateUserForm from "../../components/shared/CreateUserForm";
import { AuthContext } from "../../context/AuthContext";

export default function AddTeacherPage() {
  const { currentUser } = useContext(AuthContext);

  const maxDob = (() => {
    const d = new Date();
    d.setFullYear(d.getFullYear() - 18);
    return d.toISOString().split("T")[0];
  })();

  const fields = [
    { name: "fullName", label: "Full Name", placeholder: "Teacher Name" },
    { name: "email", label: "Email", type: "email", placeholder: "teacher@school.edu" },
    { name: "dob", label: "Date of Birth", type: "date", max: maxDob },
  ];

  return (
    <div>
      <SectionHeader title="Add Teacher" subtitle="Create a new teacher account" />
      <CreateUserForm
        title="New Teacher"
        fields={fields}
        defaultValues={{ schoolId: currentUser?.schoolId || "" }}
        onSubmit={(data) => identityApi.createTeacher(data)}
      />
    </div>
  );
}
